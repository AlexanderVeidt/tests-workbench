import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {GoodsShipmentItem} from 'src/interfaces/goods-shipment-item.model';
import {Observable} from 'rxjs';
import {environment} from "../../../environments/environment";
import {AbstractCrudService} from "../../../services/AbstractCrudService";

@Injectable({
    providedIn: 'root'
})
export class GoodsShipmentItemService extends AbstractCrudService<GoodsShipmentItem> {

    private readonly baseUrl: string;

    constructor(protected override http: HttpClient) {
        super(http);
        this.baseUrl = `${environment.apiBaseUrl}/api/goods-shipment-items`;
    }
    protected override entityUrl(): string {
        return this.baseUrl;
    }

    getById(id: number): Observable<GoodsShipmentItem> {
        return this.http.get<GoodsShipmentItem>(`${this.baseUrl}/${id}`);
    }

    getByProduct(productId: number): Observable<GoodsShipmentItem[]> {
        return this.http.get<GoodsShipmentItem[]>(`${this.baseUrl}/by-product/${productId}`);
    }

    getByDocument(documentId: number): Observable<GoodsShipmentItem[]> {
        return this.http.get<GoodsShipmentItem[]>(`${this.baseUrl}/by-document/${documentId}`);
    }

    delete(id: number): Observable<void> {
        return this.http.delete<void>(`${this.baseUrl}/${id}`);
    }
}
