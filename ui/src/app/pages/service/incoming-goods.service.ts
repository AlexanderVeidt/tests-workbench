import {AbstractCrudService} from "../../../services/AbstractCrudService";
import {Injectable} from "@angular/core";
import {IncomingGoodsDocument} from "../../../interfaces/incoming-goods-document";
import {HttpClient, HttpParams} from "@angular/common/http";
import {environment} from "../../../environments/environment";
import {Observable} from 'rxjs';

@Injectable({
    providedIn: 'root'
})
export class IncomingGoodsDocumentService extends AbstractCrudService<IncomingGoodsDocument> {

    private readonly _subUrl: string;

    constructor(protected override http: HttpClient) {
        super(http);
        this._subUrl = `${environment.apiBaseUrl}/api/goods-shipment-documents`;
    }
    protected override entityUrl(): string {
        return this._subUrl;
    }


    /**
     * Получить список документов с пагинацией и поиском
     */
    getAll(params: { query?: string; page: number; size: number }): Observable<{ items: IncomingGoodsDocument[]; total: number }> {
        const httpParams = new HttpParams()
            .set('query', params.query ?? '')
            .set('page', params.page.toString())
            .set('size', params.size.toString());

        return this.http.get<{ items: IncomingGoodsDocument[]; total: number }>(`${this._subUrl}`, { params: httpParams });
    }

    /**
     * Получить один документ по ID
     */
    getById(id: number): Observable<IncomingGoodsDocument> {
        return this.http.get<IncomingGoodsDocument>(`${this._subUrl}/${id}`);
    }

    /**
     * Сохранить документ (создание или обновление)
     */
    save(dto: IncomingGoodsDocument): Observable<number> {
        return this.http.post<number>(`${this._subUrl}`, dto);
    }

    /**
     * Провести документ
     */
    post(id: number): Observable<void> {
        return this.http.post<void>(`${this._subUrl}/${id}/post`, {});
    }

    /**
     * Отменить проведение
     */
    cancel(id: number): Observable<void> {
        return this.http.post<void>(`${this._subUrl}/${id}/cancel`, {});
    }

    /**
     * Удалить документ
     */
    delete(id: number): Observable<void> {
        return this.http.delete<void>(`${this._subUrl}/${id}`);
    }

    /**
     * Загрузить документ из файла
     */
    upload(file: File): Observable<number> {
        const formData = new FormData();
        formData.append('file', file);
        return this.http.post<number>(`${this._subUrl}/upload`, formData);
    }
}
