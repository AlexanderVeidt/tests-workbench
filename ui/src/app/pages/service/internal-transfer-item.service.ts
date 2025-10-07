import {Injectable} from "@angular/core";
import {HttpClient} from "@angular/common/http";
import {InternalTransferItemDto} from "../../../interfaces/internal-transfer-item.model";
import {Observable} from "rxjs";

@Injectable({ providedIn: 'root' })
export class InternalTransferItemService {
    private readonly baseUrl = '/api/internal-transfer-items';

    constructor(private http: HttpClient) {}

    getById(id: number): Observable<InternalTransferItemDto> {
        return this.http.get<InternalTransferItemDto>(`${this.baseUrl}/${id}`);
    }

    getByProduct(productId: number): Observable<InternalTransferItemDto[]> {
        return this.http.get<InternalTransferItemDto[]>(`${this.baseUrl}/by-product/${productId}`);
    }

    getByDocument(documentId: number): Observable<InternalTransferItemDto[]> {
        return this.http.get<InternalTransferItemDto[]>(`${this.baseUrl}/by-document/${documentId}`);
    }

    delete(id: number): Observable<void> {
        return this.http.delete<void>(`${this.baseUrl}/${id}`);
    }
}
