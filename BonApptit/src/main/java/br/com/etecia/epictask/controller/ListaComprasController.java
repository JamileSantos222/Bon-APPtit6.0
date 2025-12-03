package br.com.etecia.epictask.controller;

import br.com.etecia.epictask.model.ItemCompra;
import br.com.etecia.epictask.model.ListaCompras;
import br.com.etecia.epictask.repository.ItemCompraRepository;
import br.com.etecia.epictask.repository.ListaComprasRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/listas")
public class ListaComprasController {

    private final ListaComprasRepository listaRepo;
    private final ItemCompraRepository itemRepo;

    public ListaComprasController(ListaComprasRepository listaRepo, ItemCompraRepository itemRepo) {
        this.listaRepo = listaRepo;
        this.itemRepo = itemRepo;
    }

    // LISTA TODAS AS LISTAS
    @GetMapping
    public String listarListas(Model model) {
        model.addAttribute("listas", listaRepo.findAll());
        return "listas";
    }

    // CRIA UMA NOVA LISTA
    @PostMapping("/nova")
    public String criarLista(@RequestParam String nome) {
        ListaCompras lista = new ListaCompras();
        lista.setNome(nome);
        listaRepo.save(lista);
        return "redirect:/listas";
    }

    // DETALHE DE UMA LISTA
    @GetMapping("/{id}")
    public String verLista(@PathVariable Long id, Model model) {
        ListaCompras lista = listaRepo.findById(id).orElse(null);

        if (lista == null)
            return "redirect:/listas"; // evita erro se id não existir

        model.addAttribute("lista", lista);
        return "lista-detalhe";
    }

    // ADICIONAR ITEM À LISTA
    @PostMapping("/{id}/item")
    public String adicionarItem(
            @PathVariable Long id,
            @RequestParam String nome,
            @RequestParam int quantidade
    ) {

        ListaCompras lista = listaRepo.findById(id).orElse(null);

        if (lista == null)
            return "redirect:/listas";

        ItemCompra item = new ItemCompra();
        item.setNome(nome);
        item.setQuantidade(quantidade);
        item.setLista(lista);

        // salva direto o item no banco
        itemRepo.save(item);

        return "redirect:/listas/" + id;
    }

    // MARCAR COMO COMPRADO
    @GetMapping("/item/{itemId}/comprado")
    public String marcarComprado(@PathVariable Long itemId) {
        ItemCompra item = itemRepo.findById(itemId).orElse(null);

        if (item == null)
            return "redirect:/listas";

        item.setComprado(!item.isComprado());
        itemRepo.save(item);

        return "redirect:/listas/" + item.getLista().getId();
    }

    // EXCLUIR ITEM
    @GetMapping("/item/{itemId}/excluir")
    public String excluirItem(@PathVariable Long itemId) {
        ItemCompra item = itemRepo.findById(itemId).orElse(null);

        if (item == null)
            return "redirect:/listas";

        Long listaId = item.getLista().getId();
        itemRepo.delete(item);

        return "redirect:/listas/" + listaId;
    }

    // EXCLUIR LISTA COMPLETA
    @GetMapping("/{id}/excluir")
    public String excluirLista(@PathVariable Long id) {
        listaRepo.deleteById(id);
        return "redirect:/listas";
    }
}
