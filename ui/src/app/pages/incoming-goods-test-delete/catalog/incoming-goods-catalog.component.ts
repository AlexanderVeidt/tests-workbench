import { Component, OnInit } from '@angular/core';
import { IncomingGoodsDocumentService } from '../../service/incoming-goods.service';
import { IncomingGoodsDocument } from '../../../../interfaces/incoming-goods-document';

@Component({
    selector: 'app-incoming-goods-catalog',
    templateUrl: './incoming-goods-catalog.component.html',
    styleUrls: ['./incoming-goods-catalog.component.scss']
})
export class IncomingGoodsCatalogComponent implements OnInit {
    documents: IncomingGoodsDocument[] = [];
    query: string = '';
    pageSize: number = 20;
    first: number = 0;
    totalRows: number = 0;

    constructor(private service: IncomingGoodsDocumentService) {}

    ngOnInit(): void {
        this.loadData({});
    }

    loadData(event: any): void {
        const page = Math.floor(this.first / this.pageSize);
        this.service.getAll({
            query: this.query,
            page: page,
            size: this.pageSize
        }).subscribe(response => {
            this.documents = response.items;
            this.totalRows = response.total;
        });
    }

    edit(id?: number): void {
        // Навигация или открытие формы
        console.log('Редактировать:', id ?? 'новый');
    }

    delete(id: number): void {
        this.service.delete(id).subscribe(() => {
            this.loadData({});
        });
    }

    post(id: number): void {
        this.service.post(id).subscribe(() => {
            this.loadData({});
        });
    }

    cancel(id: number): void {
        this.service.cancel(id).subscribe(() => {
            this.loadData({});
        });
    }
}
