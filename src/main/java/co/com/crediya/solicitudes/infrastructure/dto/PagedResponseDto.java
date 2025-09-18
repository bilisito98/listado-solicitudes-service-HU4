package co.com.crediya.solicitudes.infrastructure.dto;

import java.util.List;
public class PagedResponseDto<T> {
    private List<T> content;
    private int page;
    private int size;
    private long totalElements;
    public PagedResponseDto(){ }
    public PagedResponseDto(List<T> content,int page,int size,long totalElements){
        this.content=content;this.page=page;this.size=size;this.totalElements=totalElements;
    }
    // getters/setters
    public List<T> getContent(){return content;}
    public void setContent(List<T> c){this.content=c;}
    public int getPage(){return page;}
    public void setPage(int p){this.page=p;}
    public int getSize(){return size;}
    public void setSize(int s){this.size=s;}
    public long getTotalElements(){return totalElements;}
    public void setTotalElements(long t){this.totalElements=t;}
}
