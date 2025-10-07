import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { GoodsReceiptDocument } from '../../../interfaces/goods-receipt-document.model';
import { Observable } from 'rxjs';

@Injectable({
    providedIn: 'root'
})
export class GoodsReceiptDocumentService {

    private readonly apiUrl = '/api/goods-receipt-documents';

    constructor(private http: HttpClient) {}

    getAll(): Observable<GoodsReceiptDocument[]> {
        return this.http.get<GoodsReceiptDocument[]>(this.apiUrl);
    }

    getById(id: number): Observable<GoodsReceiptDocument> {
        return this.http.get<GoodsReceiptDocument>(`${this.apiUrl}/${id}`);
    }

    create(doc: GoodsReceiptDocument): Observable<GoodsReceiptDocument> {
        return this.http.post<GoodsReceiptDocument>(this.apiUrl, doc);
    }

    update(id: number, doc: GoodsReceiptDocument): Observable<GoodsReceiptDocument> {
        return this.http.put<GoodsReceiptDocument>(`${this.apiUrl}/${id}`, doc);
    }

    delete(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }
}
