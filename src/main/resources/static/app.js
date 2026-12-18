const API_URL = "";

const formLutador = document.getElementById("form-lutador");
const formLuta = document.getElementById("form-luta");
const selectLutadorA = document.getElementById("lutadorA");
const selectLutadorB = document.getElementById("lutadorB");
const selectVencedor = document.getElementById("vencedor");
const filtroCategoria = document.getElementById("filtro-categoria");
const tabelaRanking = document.getElementById("tabela-ranking");


document.getElementById("data").valueAsDate = new Date();


async function carregarLutadores() {
    try {
        const response = await fetch(`${API_URL}/lutadores`);
        const lutadores = await response.json();

        const opcoes = lutadores
            .map(l => `<option value="${l.id}">${l.nome} "${l.apelido}" (${l.categoria.replaceAll("_", " ")})</option>`)
            .join("");

        selectLutadorA.innerHTML = `<option value="">Lutador A...</option>${opcoes}`;
        selectLutadorB.innerHTML = `<option value="">Lutador B...</option>${opcoes}`;
        selectVencedor.innerHTML = `<option value="">Vencedor (opcional em empate/NC)</option>${opcoes}`;
    } catch (erro) {
        console.error("Erro ao carregar lutadores:", erro);
    }
}


async function carregarRanking() {
    const categoria = filtroCategoria.value;
    try {
        const response = await fetch(`${API_URL}/lutadores/ranking/${categoria}`);
        const lutadores = await response.json();

        if (!lutadores || lutadores.length === 0) {
            tabelaRanking.innerHTML = `
                <tr>
                    <td colspan="5" class="empty">Nenhum lutador cadastrado nesta categoria.</td>
                </tr>`;
            return;
        }

       
        const top16 = lutadores.slice(0, 16);

        tabelaRanking.innerHTML = top16.map((l, index) => {
            const isCampeao = index === 0;
            const posicao = isCampeao
                ? `<span class="badge-campeao">C</span>`
                : `${index}º`;

            return `
                <tr class="${isCampeao ? 'linha-campeao' : ''}">
                    <td>${posicao}</td>
                    <td><strong>${l.nome}</strong></td>
                    <td>"${l.apelido}"</td>
                    <td>${l.vitorias}-${l.derrotas}-${l.empates} (${l.noContest} NC)</td>
                    <td><strong>${l.pontosRanking} pts</strong></td>
                </tr>
            `;
        }).join("");
    } catch (erro) {
        console.error("Erro ao carregar ranking:", erro);
    }
}


formLutador.addEventListener("submit", async (e) => {
    e.preventDefault();

    const payload = {
        nome: document.getElementById("nome").value.trim(),
        apelido: document.getElementById("apelido").value.trim(),
        categoria: document.getElementById("categoria").value,
        vitorias: Number(document.getElementById("vitorias").value),
        derrotas: Number(document.getElementById("derrotas").value),
        empates: Number(document.getElementById("empates").value),
        noContest: Number(document.getElementById("noContest").value)
    };

    try {
        const response = await fetch(`${API_URL}/lutadores`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });

        if (!response.ok) {
            alert("Erro ao cadastrar lutador. Verifique os dados.");
            return;
        }

        formLutador.reset();
        document.getElementById("vitorias").value = 0;
        document.getElementById("derrotas").value = 0;
        document.getElementById("empates").value = 0;
        document.getElementById("noContest").value = 0;

        filtroCategoria.value = payload.categoria;
        await carregarLutadores();
        await carregarRanking();
        alert(`Lutador ${payload.nome} cadastrado com sucesso!`);
    } catch (erro) {
        console.error("Erro na requisição:", erro);
        alert("Erro de conexão com a API.");
    }
});


formLuta.addEventListener("submit", async (e) => {
    e.preventDefault();

    const idA = Number(selectLutadorA.value);
    const idB = Number(selectLutadorB.value);
    const vencedorId = selectVencedor.value ? Number(selectVencedor.value) : null;
    const metodo = document.getElementById("metodo").value;

    const payload = {
        lutadorA: { id: idA },
        lutadorB: { id: idB },
        vencedor: (metodo === "EMPATE" || metodo === "NO_CONTEST" || !vencedorId) ? null : { id: vencedorId },
        metodo: metodo,
        data: document.getElementById("data").value,
        disputaCinturao: document.getElementById("disputaCinturao").checked
    };

    try {
        const response = await fetch(`${API_URL}/lutas`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });

        if (!response.ok) {
            alert("Não foi possível registrar a luta. Confira se os lutadores são diferentes e da mesma categoria.");
            return;
        }

        formLuta.reset();
        document.getElementById("data").valueAsDate = new Date();
        await carregarLutadores();
        await carregarRanking();
        alert("Luta registrada e ranking atualizado!");
    } catch (erro) {
        console.error("Erro na requisição:", erro);
        alert("Erro de conexão com a API.");
    }
});


filtroCategoria.addEventListener("change", carregarRanking);


carregarLutadores();
carregarRanking();