package co.com.crediya.solicitudes.infrastructure.dto;

import java.util.List;

public class PagedResponseDto<T> {
    private List<T> content;
    private int page;
    private int size;
    private long total;

    public PagedResponseDto(List<T> content, int page, int size, long total) {
        this.content = content;
        this.page = page;
        this.size = size;
        this.total = total;
    }

    public List<T> getContent() { return content; }
    public int getPage() { return page; }
    public int getSize() { return size; }
    public long getTotal() { return total; }
}
