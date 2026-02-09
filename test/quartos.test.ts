import assert from "node:assert/strict";
import {
    InMemoryQuartoRepository,
    QuartoService,
    criarCama,
    type QuartoCadastroInput,
    type QuartoEdicaoInput,
} from "../src/quartos";

function runTest(name: string, fn: () => void): void {
    try {
        fn();
        console.log(`OK - ${name}`);
    } catch (error) {
        console.error(`FALHA - ${name}`);
        throw error;
    }
}

function assertThrows(message: string, fn: () => void): void {
    let lançou = false;
    try {
        fn();
    } catch {
        lançou = true;
    }
    assert.equal(lançou, true, message);
}

runTest("Cadastro de quarto com dados validos", () => {
    const repositorio = new InMemoryQuartoRepository();
    const service = new QuartoService(repositorio);

    const input: QuartoCadastroInput = {
        numero: 101,
        capacidade: 2,
        tipo: "Moderno",
        precoHora: 120,
        temFrigobar: true,
        camas: [criarCama("Queen", 1)],
    };

    const quarto = service.cadastrarQuarto(input);

    assert.equal(quarto.numero, 101);
    assert.equal(quarto.tipo, "Moderno");
    assert.equal(quarto.precoHora, 120);
    assert.equal(quarto.camas.length, 1);
});

runTest("Cadastro de quarto com numero duplicado deve falhar", () => {
    const repositorio = new InMemoryQuartoRepository();
    const service = new QuartoService(repositorio);

    service.cadastrarQuarto({
        numero: 101,
        capacidade: 2,
        tipo: "Basico",
        precoHora: 100,
    });

    assertThrows("Deveria falhar ao cadastrar numero duplicado", () => {
        service.cadastrarQuarto({
            numero: 101,
            capacidade: 3,
            tipo: "Luxo",
            precoHora: 200,
        });
    });
});

runTest("Edicao de quarto atualiza dados", () => {
    const repositorio = new InMemoryQuartoRepository();
    const service = new QuartoService(repositorio);

    service.cadastrarQuarto({
        numero: 202,
        capacidade: 2,
        tipo: "Basico",
        precoHora: 90,
        temTV: false,
    });

    const edicao: QuartoEdicaoInput = {
        capacidade: 4,
        precoHora: 150,
        temTV: true,
        status: "Ocupado",
        camas: [criarCama("King", 1), criarCama("Solteiro", 1)],
    };

    const atualizado = service.editarQuarto(202, edicao);

    assert.equal(atualizado.capacidade, 4);
    assert.equal(atualizado.precoHora, 150);
    assert.equal(atualizado.temTV, true);
    assert.equal(atualizado.status, "Ocupado");
    assert.equal(atualizado.camas.length, 2);
});

runTest("Edicao de quarto inexistente deve falhar", () => {
    const repositorio = new InMemoryQuartoRepository();
    const service = new QuartoService(repositorio);

    assertThrows("Deveria falhar ao editar quarto inexistente", () => {
        service.editarQuarto(999, { precoHora: 120 });
    });
});
