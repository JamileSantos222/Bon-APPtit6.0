package br.com.etecia.epictask.controller;

import br.com.etecia.epictask.repository.ItemCompraRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class GastosController {

    private final ItemCompraRepository itemRepo;

    public GastosController(ItemCompraRepository itemRepo) {
        this.itemRepo = itemRepo;
    }

    @GetMapping("/gastos")
    public String relatorio(@RequestParam(required = false) Integer mes,
                            @RequestParam(required = false) Integer ano,
                            Model model) {

        // Mês e ano padrão
        LocalDate hoje = LocalDate.now();
        int m = (mes == null ? hoje.getMonthValue() : mes);
        int a = (ano == null ? hoje.getYear() : ano);

        YearMonth filtro = YearMonth.of(a, m);

        // Filtra itens do mês
        List<?> itens = itemRepo.findAll().stream()
                .filter(i -> {
                    if (i.getDataCompra() == null) return false;
                    return YearMonth.from(i.getDataCompra()).equals(filtro);
                })
                .collect(Collectors.toList());

        // Total gasto = itens comprados
        double totalGasto = itemRepo.findAll().stream()
                .filter(i -> i.getDataCompra() != null &&
                        i.isComprado() &&
                        YearMonth.from(i.getDataCompra()).equals(filtro))
                .mapToDouble(i -> i.getPrecoUnitario() * i.getQuantidade())
                .sum();

        // Total planejado = itens NÃO comprados
        double totalPlanejado = itemRepo.findAll().stream()
                .filter(i -> i.getDataCompra() != null &&
                        !i.isComprado() &&
                        YearMonth.from(i.getDataCompra()).equals(filtro))
                .mapToDouble(i -> i.getPrecoUnitario() * i.getQuantidade())
                .sum();

        // Categoria → Soma de valores
        Map<String, Double> gastosPorCategoria =
                itemRepo.findAll().stream()
                        .filter(i -> i.getDataCompra() != null &&
                                YearMonth.from(i.getDataCompra()).equals(filtro))
                        .collect(Collectors.groupingBy(
                                i -> i.getCategoria(),
                                Collectors.summingDouble(i -> i.getPrecoUnitario() * i.getQuantidade())
                        ));

        /* ENVIA PARA O HTML */
        model.addAttribute("gastos", itens);
        model.addAttribute("mes", m);
        model.addAttribute("ano", a);
        model.addAttribute("totalGasto", totalGasto);
        model.addAttribute("totalPlanejado", totalPlanejado);
        model.addAttribute("categorias", gastosPorCategoria);

        return "gastos";
    }
}
