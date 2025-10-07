import {Injectable} from "@angular/core";
import {HttpClient} from "@angular/common/http";
import {InternalTransferDocumentDto} from "../../../interfaces/internal-transfer-document.model";
import {Observable} from "rxjs";

@Injectable({ providedIn: 'root' })
export class InternalTransferDocumentService {
    private readonly baseUrl = '/api/internal-transfer-documents';

    constructor(private http: HttpClient) {}

    getAll(): Observable<InternalTransferDocumentDto[]> {
        return this.http.get<InternalTransferDocumentDto[]>(this.baseUrl);
    }

    getById(id: number): Observable<InternalTransferDocumentDto> {
        return this.http.get<InternalTransferDocumentDto>(`${this.baseUrl}/${id}`);
    }

    create(dto: InternalTransferDocumentDto): Observable<InternalTransferDocumentDto> {
        return this.http.post<InternalTransferDocumentDto>(this.baseUrl, dto);
    }

    update(id: number, dto: InternalTransferDocumentDto): Observable<InternalTransferDocumentDto> {
        return this.http.put<InternalTransferDocumentDto>(`${this.baseUrl}/${id}`, dto);
    }

    delete(id: number): Observable<void> {
        return this.http.delete<void>(`${this.baseUrl}/${id}`);
    }

    post(id: number): Observable<void> {
        return this.http.post<void>(`${this.baseUrl}/${id}/post`, {});
    }

    unpost(id: number): Observable<void> {
        return this.http.post<void>(`${this.baseUrl}/${id}/unpost`, {});
    }
}
