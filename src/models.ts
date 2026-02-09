export type TipoQuarto = "Basico" | "Moderno" | "Luxo";
export type StatusQuarto = "Livre" | "Ocupado" | "Manutencao" | "Limpeza";
export type TipoCama = "Solteiro" | "King" | "Queen";
export type StatusReserva = "Ativa" | "Cancelada" | "Concluida";

export interface Cama {
    tipo: TipoCama;
    quantidade: number;
}

export class Quarto {
    public readonly numero: number;
    public readonly capacidade: number;
    public readonly tipo: TipoQuarto;
    public readonly precoHora: number;
    public readonly temFrigobar: boolean;
    public readonly temCafeManha: boolean;
    public readonly temArCondicionado: boolean;
    public readonly temTV: boolean;
    private _status: StatusQuarto;
    private _camas: Cama[];

    constructor(params: {
        numero: number;
        capacidade: number;
        tipo: TipoQuarto;
        precoHora: number;
        temFrigobar?: boolean;
        temCafeManha?: boolean;
        temArCondicionado?: boolean;
        temTV?: boolean;
        status?: StatusQuarto;
        camas?: Cama[];
    }) {
        if (!Number.isInteger(params.numero) || params.numero <= 0) {
            throw new Error("Numero do quarto invalido.");
        }
        if (!Number.isInteger(params.capacidade) || params.capacidade <= 0) {
            throw new Error("Capacidade invalida.");
        }
        if (params.precoHora <= 0) {
            throw new Error("Preco por hora invalido.");
        }

        this.numero = params.numero;
        this.capacidade = params.capacidade;
        this.tipo = params.tipo;
        this.precoHora = params.precoHora;
        this.temFrigobar = Boolean(params.temFrigobar);
        this.temCafeManha = Boolean(params.temCafeManha);
        this.temArCondicionado = Boolean(params.temArCondicionado);
        this.temTV = Boolean(params.temTV);
        this._status = params.status ?? "Livre";
        this._camas = params.camas ? [...params.camas] : [];
    }

    get status(): StatusQuarto {
        return this._status;
    }

    get camas(): ReadonlyArray<Cama> {
        return this._camas;
    }

    atualizarStatus(novoStatus: StatusQuarto): void {
        this._status = novoStatus;
    }

    definirCamas(camas: Cama[]): void {
        camas.forEach((cama) => {
            if (!Number.isInteger(cama.quantidade) || cama.quantidade <= 0) {
                throw new Error("Quantidade de camas invalida.");
            }
        });
        this._camas = [...camas];
    }
}

export class Hospede {
    public readonly nome: string;
    public readonly sobrenome: string;
    public readonly cpf: string;
    public readonly email: string;

    constructor(params: { nome: string; sobrenome: string; cpf: string; email: string }) {
        if (!params.nome.trim()) {
            throw new Error("Nome do hospede obrigatorio.");
        }
        if (!params.sobrenome.trim()) {
            throw new Error("Sobrenome do hospede obrigatorio.");
        }
        if (!validarCpf(params.cpf)) {
            throw new Error("CPF invalido.");
        }
        if (!params.email.includes("@")) {
            throw new Error("Email invalido.");
        }

        this.nome = params.nome.trim();
        this.sobrenome = params.sobrenome.trim();
        this.cpf = normalizarCpf(params.cpf);
        this.email = params.email.trim().toLowerCase();
    }

    get nomeCompleto(): string {
        return `${this.nome} ${this.sobrenome}`.trim();
    }
}

export class Reserva {
    public readonly codigo: string;
    public readonly hospede: Hospede;
    public readonly quarto: Quarto;
    public readonly dataCheckin: Date;
    public readonly dataCheckout: Date;
    private _status: StatusReserva;

    constructor(params: {
        codigo: string;
        hospede: Hospede;
        quarto: Quarto;
        dataCheckin: Date;
        dataCheckout: Date;
        status?: StatusReserva;
    }) {
        if (!params.codigo.trim()) {
            throw new Error("Codigo da reserva obrigatorio.");
        }
        if (params.dataCheckout <= params.dataCheckin) {
            throw new Error("Checkout deve ser apos o checkin.");
        }

        this.codigo = params.codigo.trim();
        this.hospede = params.hospede;
        this.quarto = params.quarto;
        this.dataCheckin = new Date(params.dataCheckin);
        this.dataCheckout = new Date(params.dataCheckout);
        this._status = params.status ?? "Ativa";
    }

    get status(): StatusReserva {
        return this._status;
    }

    cancelar(): void {
        this._status = "Cancelada";
    }

    concluir(): void {
        this._status = "Concluida";
    }
}

// Normaliza CPF para comparacoes e persistencia consistentes.
function normalizarCpf(cpf: string): string {
    return cpf.replace(/\D/g, "");
}

// Valida formato basico e bloqueia sequencias invalidas.
function validarCpf(cpf: string): boolean {
    const numeros = normalizarCpf(cpf);
    if (numeros.length !== 11) {
        return false;
    }
    if (/^(\d)\1{10}$/.test(numeros)) {
        return false;
    }
    return true;
}
