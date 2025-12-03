package br.com.etecia.epictask.controller;

import br.com.etecia.epictask.model.Produto;
import br.com.etecia.epictask.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.*;
import java.util.stream.Collectors;

@Controller
public class ReceitasController {

    @Autowired
    private ProdutoRepository produtoRepository;

    private final List<Map<String, Object>> receitas = List.of(
            Map.of(
                    "nome", "Panqueca de Banana",
                    "tempoPreparo", "20 minutos",
                    "categoria", "Café da manhã",
                    "ingredientes", List.of("2 bananas maduras", "2 ovos", "1/2 xícara de farinha de aveia", "1 colher de chá de canela"),
                    "modoPreparo", "Amasse as bananas, misture com os ovos, farinha e canela. Cozinhe em frigideira até dourar dos dois lados.",
                    "imagemUrl", "https://images.unsplash.com/photo-1581428283071-62f7f4902d87?auto=format&fit=crop&w=687&q=80"
            ),
            Map.of(
                    "nome", "Bolo de Cenoura",
                    "tempoPreparo", "50 minutos",
                    "categoria", "Sobremesa",
                    "ingredientes", List.of("3 cenouras médias", "4 ovos", "1 xícara de óleo", "2 xícaras de açúcar", "2 e 1/2 xícaras de farinha de trigo", "1 colher de sopa de fermento"),
                    "modoPreparo", "Bata cenoura, ovos e óleo. Misture açúcar, farinha e fermento. Asse em forno médio por 40 minutos.",
                    "imagemUrl", "https://images.unsplash.com/photo-1641640267000-320d420711c9?auto=format&fit=crop&q=80&w=1025"
            ),
            Map.of(
                    "nome", "Salada Mediterrânea",
                    "tempoPreparo", "15 minutos",
                    "categoria", "Almoço",
                    "ingredientes", List.of("Tomate-cereja", "Pepino", "Azeitonas pretas", "Queijo feta", "Azeite de oliva", "Orégano"),
                    "modoPreparo", "Corte os vegetais, misture com azeite e orégano, finalize com queijo feta esfarelado.",
                    "imagemUrl", "https://plus.unsplash.com/premium_photo-1690561082420-fad21ede2431?auto=format&fit=crop&w=687&q=80"
            ),
            Map.of(
                    "nome", "Frango ao Curry",
                    "tempoPreparo", "35 minutos",
                    "categoria", "Jantar",
                    "ingredientes", List.of("500g de peito de frango", "1 cebola", "2 dentes de alho", "1 colher de sopa de curry em pó", "Leite de coco", "Azeite", "Sal e pimenta"),
                    "modoPreparo", "Refogue cebola e alho, acrescente o frango e o curry. Cozinhe até dourar, adicione leite de coco e deixe apurar.",
                    "imagemUrl", "https://plus.unsplash.com/premium_photo-1661419883163-bb4df1c10109?auto=format&fit=crop&q=80&w=687"
            ),
            Map.of(
    "nome", "Vitamina de Morango",
    "tempoPreparo", "5 minutos",
    "categoria", "Café da manhã",
    "ingredientes", List.of("1 copo de leite", "6 morangos", "2 colheres de açúcar", "Gelo"),
    "modoPreparo", "Bata todos os ingredientes no liquidificador até ficar cremoso.",
    "imagemUrl", "https://images.unsplash.com/photo-1579954115545-a95591f28bfc?q=80&w=1170&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
),
        Map.of(
    "nome", "Omelete de Queijo",
    "tempoPreparo", "10 minutos",
    "categoria", "Café da manhã",
    "ingredientes", List.of("2 ovos", "Queijo ralado", "Sal", "Pimenta", "Azeite"),
    "modoPreparo", "Bata os ovos, adicione sal e pimenta. Aqueça o azeite, coloque a mistura e finalize com queijo.",
    "imagemUrl", "https://images.unsplash.com/photo-1510693206972-df098062cb71?q=80&w=998&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
),
Map.of(
    "nome", "Arroz com Cenoura",
    "tempoPreparo", "25 minutos",
    "categoria", "Almoço",
    "ingredientes", List.of("Arroz", "Cenoura ralada", "Alho", "Óleo", "Sal"),
    "modoPreparo", "Refogue alho e cenoura, acrescente arroz e sal. Cozinhe normalmente.",
    "imagemUrl", "https://images.unsplash.com/photo-1742599361489-a29ca87f92a9?q=80&w=764&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
),
Map.of(
    "nome", "Abobrinha Refogada",
    "tempoPreparo", "15 minutos",
    "categoria", "Almoço",
    "ingredientes", List.of("Abobrinha", "Cebola", "Sal", "Pimenta", "Azeite"),
    "modoPreparo", "Refogue cebola no azeite, adicione a abobrinha e tempere a gosto.",
    "imagemUrl", "https://images.unsplash.com/photo-1600950902060-0728ccebaa1f?q=80&w=1169&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"

),
Map.of(
    "nome", "Estrogonofe Simples",
    "tempoPreparo", "30 minutos",
    "categoria", "Jantar",
    "ingredientes", List.of("Frango", "Creme de leite", "Molho de tomate", "Cebola", "Alho", "Sal"),
    "modoPreparo", "Refogue frango, cebola e alho. Adicione molho e creme de leite e cozinhe por 10 minutos.",
    "imagemUrl", "https://images.unsplash.com/photo-1644592219048-5c070fd3c91c?q=80&w=961&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
),
Map.of(
    "nome", "Sopa de Legumes",
    "tempoPreparo", "40 minutos",
    "categoria", "Jantar",
    "ingredientes", List.of("Batata", "Cenoura", "Chuchu", "Cebola", "Água", "Sal"),
    "modoPreparo", "Corte os legumes, refogue e cozinhe até ficarem macios.",
    "imagemUrl", "https://images.unsplash.com/photo-1643786661490-966f1877effa?q=80&w=1170&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
),
Map.of(
    "nome", "Pudim de Leite Condensado",
    "tempoPreparo", "1h30",
    "categoria", "Sobremesa",
    "ingredientes", List.of("Leite condensado", "Leite", "Ovos", "Açúcar"),
    "modoPreparo", "Bata tudo, coloque na forma caramelizada e asse em banho-maria.",
    "imagemUrl", "https://images.unsplash.com/photo-1702728109878-c61a98d80491?q=80&w=1170&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
),
Map.of(
    "nome", "Cookies de Chocolate",
    "tempoPreparo", "35 minutos",
    "categoria", "Sobremesa",
    "ingredientes", List.of("Farinha", "Manteiga", "Açúcar", "Ovo", "Chocolate picado", "Fermento"),
    "modoPreparo", "Misture tudo, modele os cookies e asse por 15 minutos.",
    "imagemUrl", "https://images.unsplash.com/photo-1590080874088-eec64895b423?q=80&w=894&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
),
Map.of(
    "nome", "Tacos de Carne",
    "tempoPreparo", "25 minutos",
    "categoria", "Jantar",
    "ingredientes", List.of("Carne moída", "Tortilhas", "Cebola", "Alface", "Tomate", "Temperos"),
    "modoPreparo", "Refogue a carne com temperos, monte nas tortilhas com os demais ingredientes.",
    "imagemUrl", "https://images.unsplash.com/photo-1666307635004-3900f0bad9fa?q=80&w=687&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
),
Map.of(
    "nome", "Coxinha Tradicional",
    "tempoPreparo", "1 hora",
    "categoria", "Lanche",
    "ingredientes", List.of(
            "2 xícaras de farinha de trigo",
            "2 xícaras de caldo de frango",
            "2 colheres de sopa de manteiga",
            "Peito de frango desfiado",
            "Cebola",
            "Alho",
            "Requeijão (opcional)",
            "Farinha de rosca",
            "Ovos",
            "Sal"
    ),
    "modoPreparo", "Ferva o caldo com manteiga, adicione a farinha e mexa até formar massa. Recheie com frango temperado (e requeijão se quiser). Modele, passe no ovo e na farinha de rosca, depois frite.",
    "imagemUrl", "https://sabores-new.s3.amazonaws.com/public/2025/01/COXINHA-scaled.jpg"
),
Map.of(
    "nome", "Lasanha à Bolonhesa",
    "tempoPreparo", "1 hora",
    "categoria", "Almoço",
    "ingredientes", List.of(
            "Massa para lasanha",
            "500g de carne moída",
            "Molho de tomate",
            "Cebola",
            "Alho",
            "Queijo mussarela",
            "Presunto",
            "Sal",
            "Orégano"
    ),
    "modoPreparo", "Refogue carne com cebola e alho, adicione molho. Em uma travessa, faça camadas de massa, molho, presunto e queijo. Repita e finalize com queijo por cima. Asse por 30 minutos.",
    "imagemUrl", "https://images.unsplash.com/photo-1709429790175-b02bb1b19207?q=80&w=1332&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
),
Map.of(
    "nome", "Feijoada Completa",
    "tempoPreparo", "2 horas",
    "categoria", "Almoço",
    "ingredientes", List.of(
            "Feijão preto",
            "Carne seca",
            "Linguiça calabresa",
            "Costelinha",
            "Alho",
            "Cebola",
            "Folha de louro",
            "Sal"
    ),
    "modoPreparo", "Cozinhe o feijão com louro. Em outra panela, refogue carnes dessalgadas, alho e cebola. Misture tudo e deixe apurar até engrossar.",
    "imagemUrl", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSVJsMRHakf6pJEWTeyTd0jEPitmci_4Ach8w&s"
),
Map.of(
    "nome", "Cuscuz Nordestino",
    "tempoPreparo", "15 minutos",
    "categoria", "Café da manhã",
    "ingredientes", List.of(
            "1 xícara de flocos de milho",
            "1/2 xícara de água",
            "Sal",
            "Manteiga"
    ),
    "modoPreparo", "Hidrate o cuscuz com água e sal por 5 minutos. Cozinhe no cuscuzeiro por 10 minutos. Sirva com manteiga.",
    "imagemUrl", "https://guiadacozinha.com.br/wp-content/uploads/2024/04/cuscuz-nordestino.jpg"
),
Map.of(
    "nome", "Mousse de Chocolate",
    "tempoPreparo", "3 horas (geladeira)",
    "categoria", "Sobremesa",
    "ingredientes", List.of(
            "1 barra de chocolate meio amargo",
            "1 lata de creme de leite",
            "3 ovos",
            "Açúcar"
    ),
    "modoPreparo", "Derreta o chocolate, misture com creme de leite. Bata clara em neve com açúcar e incorpore delicadamente. Leve à geladeira até firmar.",
    "imagemUrl", "https://franccini.com.br/wp-content/uploads/2023/04/mousse-chocolate-franccini-2.jpg"
),
Map.of(
    "nome", "Bombom de Uva",
    "tempoPreparo", "30 minutos",
    "categoria", "Sobremesa",
    "ingredientes", List.of(
            "Uvas verdes",
            "1 lata de leite condensado",
            "1 colher de manteiga",
            "Chocolate meio amargo"
    ),
    "modoPreparo", "Faça um brigadeiro branco com leite condensado e manteiga. Envolva cada uva no brigadeiro, leve ao freezer por 10 minutos. Banhe no chocolate derretido e deixe secar.",
    "imagemUrl", "https://www.confeiteiradesucesso.com/wp-content/uploads/2020/04/bombomuvafb.jpg"
),
Map.of(
    "nome", "Brigadeiro Tradicional",
    "tempoPreparo", "20 minutos",
    "categoria", "Sobremesa",
    "ingredientes", List.of(
            "1 lata de leite condensado",
            "2 colheres de sopa de chocolate em pó",
            "1 colher de sopa de manteiga",
            "Granulado para enrolar"
    ),
    "modoPreparo", "Misture leite condensado, chocolate em pó e manteiga em uma panela. Cozinhe em fogo baixo mexendo sempre até desgrudar do fundo. Deixe esfriar, enrole e passe no granulado.",
    "imagemUrl", "https://t3.ftcdn.net/jpg/03/90/26/64/360_F_390266447_2IOHQkCeQMLgLkXSCIIfxaG18uD7mUZf.jpg"
)















    );

    // Exibe todas as receitas com filtro de nome
    @GetMapping("/receitas")
    public String listarReceitas(@RequestParam(required = false) String filtro, Model model) {
        List<Map<String, Object>> filtradas = receitas;

        if (filtro != null && !filtro.isEmpty()) {
            String busca = filtro.toLowerCase(Locale.ROOT);
            filtradas = receitas.stream()
                    .filter(r -> ((String) r.get("nome")).toLowerCase(Locale.ROOT).contains(busca))
                    .collect(Collectors.toList());
        }

        model.addAttribute("receitas", filtradas);
        model.addAttribute("titulo", "Receitas Disponíveis");
        model.addAttribute("filtro", filtro);
        return "receitas";
    }

    // Exibe apenas as sugeridas com base no estoque
    @GetMapping("/receitas/sugeridas")
    public String sugerirReceitas(Model model) {
        List<Produto> produtosDisponiveis = produtoRepository.findByQuantidadeGreaterThan(0);

        Set<String> nomesProdutos = produtosDisponiveis.stream()
                .map(p -> p.getNome().toLowerCase(Locale.ROOT))
                .collect(Collectors.toSet());

        List<Map<String, Object>> receitasSugeridas = receitas.stream()
                .filter(receita -> {
                    @SuppressWarnings("unchecked")
                    List<String> ingredientes = (List<String>) receita.get("ingredientes");
                    long encontrados = ingredientes.stream()
                            .filter(i -> nomesProdutos.contains(i.toLowerCase(Locale.ROOT)))
                            .count();
                    return encontrados >= (ingredientes.size() / 2.0);
                })
                .collect(Collectors.toList());

        model.addAttribute("receitas", receitasSugeridas);
        model.addAttribute("titulo", "Receitas Sugeridas");
        return "receitas";
    }
}
