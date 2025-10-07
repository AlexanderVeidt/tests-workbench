import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {GoodsShipmentDocument} from 'src/interfaces/goods-shipment-document.model';
import {Observable} from 'rxjs';
import {AbstractCrudService} from "../../../services/AbstractCrudService";
import {environment} from "../../../environments/environment";

@Injectable({
    providedIn: 'root'
})
export class GoodsShipmentDocumentService extends AbstractCrudService<GoodsShipmentDocument> {

    private readonly baseUrl: string;

    constructor(protected override http: HttpClient) {
        super(http);
        this.baseUrl = `${environment.apiBaseUrl}/api/goods-shipment-documents`;
    }

    protected override entityUrl(): string {
        return this.baseUrl;
    }

    createAndReturn(dto: GoodsShipmentDocument): Observable<GoodsShipmentDocument> {
        return this.http.post<GoodsShipmentDocument>(this.baseUrl, dto);
    }

    updateAndReturn(id: number, dto: GoodsShipmentDocument): Observable<GoodsShipmentDocument> {
        return this.http.put<GoodsShipmentDocument>(`${this.baseUrl}/${id}`, dto);
    }

    override delete(id: number): Observable<void> {
        return this.http.delete<void>(`${this.baseUrl}/${id}`);
    }

    getById(id: number): Observable<GoodsShipmentDocument> {
        return this.http.get<GoodsShipmentDocument>(`${this.baseUrl}/${id}`);
    }

    getAll(): Observable<GoodsShipmentDocument[]> {
        return this.http.get<GoodsShipmentDocument[]>(this.baseUrl);
    }

    post(id: number): Observable<void> {
        return this.http.post<void>(`${this.baseUrl}/${id}/post`, {});
    }

    unpost(id: number): Observable<void> {
        return this.http.post<void>(`${this.baseUrl}/${id}/unpost`, {});
    }
}
