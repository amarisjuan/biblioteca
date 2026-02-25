package com.desarrolloweb.amaris.utils.paginator;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;

public class PageRender<T> {

    private final String url;
    private final Page<T> page;

    private final int totalPaginas;
    private final int numElementosPorPagina;
    private final int pageNumber;

    private final List<ItemPage> items;

    public PageRender(String url, Page<T> page) {
        this.url = url;
        this.page = page;
        this.items = new ArrayList<>();

        this.numElementosPorPagina = 5; // ventana de enlaces
        this.totalPaginas = page.getTotalPages();
        this.pageNumber = page.getNumber();

        int desde = Math.max(0, pageNumber - numElementosPorPagina / 2);
        int hasta = Math.min(totalPaginas, desde + numElementosPorPagina);

        if (hasta - desde < numElementosPorPagina) {
            desde = Math.max(0, hasta - numElementosPorPagina);
        }

        for (int i = desde; i < hasta; i++) {
            items.add(new ItemPage(i, pageNumber == i));
        }
    }

    public String getUrl() { return url; }
    public List<ItemPage> getItems() { return items; }
    public int getPageNumber() { return pageNumber; }

    // NUEVOS getters usados por el fragmento
    public int getTotalPaginas() { return totalPaginas; }
    public int getPrimera() { return 0; }
    public int getUltima() { return Math.max(totalPaginas - 1, 0); }
    public boolean isHasPrevious() { return page.hasPrevious(); }
    public boolean isHasNext() { return page.hasNext(); }

    // Compatibles con Thymeleaf si quisieras usarlos
    public boolean isFirst() { return page.isFirst(); }
    public boolean isLast()  { return page.isLast(); }
}
