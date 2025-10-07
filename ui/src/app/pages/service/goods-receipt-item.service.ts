import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { GoodsReceiptItem } from '../../../interfaces/goods-receipt-item.model';
import { Observable } from 'rxjs';

@Injectable({
    providedIn: 'root'
})
export class GoodsReceiptItemService {
    private readonly apiUrl = '/api/items';

    constructor(private http: HttpClient) {}

    getAll(): Observable<GoodsReceiptItem[]> {
        return this.http.get<GoodsReceiptItem[]>(this.apiUrl);
    }

    getById(id: number): Observable<GoodsReceiptItem> {
        return this.http.get<GoodsReceiptItem>(`${this.apiUrl}/${id}`);
    }

    create(item: GoodsReceiptItem): Observable<GoodsReceiptItem> {
        return this.http.post<GoodsReceiptItem>(this.apiUrl, item);
    }

    update(id: number, item: GoodsReceiptItem): Observable<GoodsReceiptItem> {
        return this.http.put<GoodsReceiptItem>(`${this.apiUrl}/${id}`, item);
    }

    delete(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }
}
