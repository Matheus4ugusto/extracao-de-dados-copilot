import { Cama, Quarto, StatusQuarto, TipoCama, TipoQuarto } from "./models";

export interface QuartoCadastroInput {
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
}

export interface QuartoEdicaoInput {
    capacidade?: number;
    tipo?: TipoQuarto;
    precoHora?: number;
    temFrigobar?: boolean;
    temCafeManha?: boolean;
    temArCondicionado?: boolean;
    temTV?: boolean;
    status?: StatusQuarto;
    camas?: Cama[];
}

export interface QuartoListagemItem {
    numero: number;
    tipo: TipoQuarto;
    precoHora: number;
    disponibilidade: StatusQuarto;
}

// Contrato permite trocar a persistencia sem alterar o servico.
export interface QuartoRepository {
    adicionar(quarto: Quarto): void;
    atualizar(quarto: Quarto): void;
    obter(numero: number): Quarto | undefined;
    listar(): Quarto[];
}

export class QuartoDuplicadoError extends Error {
    constructor(numero: number) {
        super(`Numero de quarto ja cadastrado: ${numero}.`);
        this.name = "QuartoDuplicadoError";
    }
}

export class QuartoNaoEncontradoError extends Error {
    constructor(numero: number) {
        super(`Quarto nao encontrado: ${numero}.`);
        this.name = "QuartoNaoEncontradoError";
    }
}

// Implementacao simples para testes e desenvolvimento local.
export class InMemoryQuartoRepository implements QuartoRepository {
    private readonly quartos = new Map<number, Quarto>();

    adicionar(quarto: Quarto): void {
        if (this.quartos.has(quarto.numero)) {
            throw new QuartoDuplicadoError(quarto.numero);
        }
        this.quartos.set(quarto.numero, this.clonar(quarto));
    }

    atualizar(quarto: Quarto): void {
        if (!this.quartos.has(quarto.numero)) {
            throw new QuartoNaoEncontradoError(quarto.numero);
        }
        this.quartos.set(quarto.numero, this.clonar(quarto));
    }

    obter(numero: number): Quarto | undefined {
        const quarto = this.quartos.get(numero);
        return quarto ? this.clonar(quarto) : undefined;
    }

    listar(): Quarto[] {
        return Array.from(this.quartos.values()).map((quarto) => this.clonar(quarto));
    }

    private clonar(quarto: Quarto): Quarto {
        return new Quarto({
            numero: quarto.numero,
            capacidade: quarto.capacidade,
            tipo: quarto.tipo,
            precoHora: quarto.precoHora,
            temFrigobar: quarto.temFrigobar,
            temCafeManha: quarto.temCafeManha,
            temArCondicionado: quarto.temArCondicionado,
            temTV: quarto.temTV,
            status: quarto.status,
            camas: Array.from(quarto.camas),
        });
    }
}

export class QuartoService {
    constructor(private readonly repositorio: QuartoRepository) { }

    cadastrarQuarto(input: QuartoCadastroInput): Quarto {
        const quarto = new Quarto({
            numero: input.numero,
            capacidade: input.capacidade,
            tipo: input.tipo,
            precoHora: input.precoHora,
            temFrigobar: input.temFrigobar,
            temCafeManha: input.temCafeManha,
            temArCondicionado: input.temArCondicionado,
            temTV: input.temTV,
            status: input.status,
            camas: input.camas,
        });

        this.repositorio.adicionar(quarto);
        return quarto;
    }

    editarQuarto(numero: number, input: QuartoEdicaoInput): Quarto {
        const atual = this.repositorio.obter(numero);
        if (!atual) {
            throw new Error("Quarto nao encontrado.");
        }

        // Recriacao evita mutacoes diretas e centraliza validacoes.
        const quartoAtualizado = this.recriarQuarto(atual, input);

        this.repositorio.atualizar(quartoAtualizado);
        return quartoAtualizado;
    }

    listarQuartos(): QuartoListagemItem[] {
        return this.repositorio.listar().map((quarto) => ({
            numero: quarto.numero,
            tipo: quarto.tipo,
            precoHora: quarto.precoHora,
            disponibilidade: quarto.status,
        }));
    }

    definirCamas(numero: number, camas: Cama[]): Quarto {
        const atual = this.repositorio.obter(numero);
        if (!atual) {
            throw new Error("Quarto nao encontrado.");
        }

        // Reaproveita a mesma regra de construcao ao atualizar camas.
        const quartoAtualizado = this.recriarQuarto(atual, { camas });

        this.repositorio.atualizar(quartoAtualizado);
        return quartoAtualizado;
    }

    private recriarQuarto(atual: Quarto, input: QuartoEdicaoInput): Quarto {
        return new Quarto({
            numero: atual.numero,
            capacidade: input.capacidade ?? atual.capacidade,
            tipo: input.tipo ?? atual.tipo,
            precoHora: input.precoHora ?? atual.precoHora,
            temFrigobar: input.temFrigobar ?? atual.temFrigobar,
            temCafeManha: input.temCafeManha ?? atual.temCafeManha,
            temArCondicionado: input.temArCondicionado ?? atual.temArCondicionado,
            temTV: input.temTV ?? atual.temTV,
            status: input.status ?? atual.status,
            camas: input.camas ?? Array.from(atual.camas),
        });
    }
}

export function criarCama(tipo: TipoCama, quantidade: number): Cama {
    if (!Number.isInteger(quantidade) || quantidade <= 0) {
        throw new Error("Quantidade de camas invalida.");
    }
    return { tipo, quantidade };
}
