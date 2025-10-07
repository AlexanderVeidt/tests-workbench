import {Component, OnInit} from "@angular/core";
import {GoodsShipmentDocument} from "../../../../interfaces/goods-shipment-document.model";
import {GoodsShipmentDocumentService} from "@/pages/service/goods-shipment-document.service";
import {TableLazyLoadEvent, TableModule} from "primeng/table";
import {Button} from "primeng/button";
import {FormsModule} from "@angular/forms";
import {InputText} from "primeng/inputtext";
import {AutoCompleteModule} from "primeng/autocomplete";
import {Router} from '@angular/router';
import {CommonModule} from "@angular/common";

@Component({
    standalone: true,
    selector: 'app-goods-shipment-document-catalog',
    templateUrl: './goods-shipment-document-catalog.component.html',
    styleUrls: ['./goods-shipment-document-catalog.component.css'],
    imports: [Button, TableModule, FormsModule, InputText, AutoCompleteModule, CommonModule]
})
export class GoodsShipmentDocumentCatalogComponent implements OnInit {

    documents: GoodsShipmentDocument[] = [];

    totalRows!: number;
    query = '';
    first = 0;
    pageSize = 10;

    constructor(private service: GoodsShipmentDocumentService, private router: Router) {}

    loadData(event: TableLazyLoadEvent): void {
        if (event.first !== undefined) {
            this.first = event.first;
        }
        if (event.rows != null && event.rows !== 0) {
            this.pageSize = event.rows;
        }

        this.service.getAll().subscribe(docs => this.documents = docs);
    }

    createAndReturn(): void {
        this.router.navigate(['goods-shipment/from']);
    }

    ngOnInit(): void {
        this.service.getAll().subscribe(docs => this.documents = docs);
    }

    delete(id: number): void {
        this.service.delete(id).subscribe(() => {
            this.documents = this.documents.filter(d => d.id !== id);
        });
    }

    post(id: number): void {
        this.service.post(id).subscribe();
    }

    unpost(id: number): void {
        this.service.unpost(id).subscribe();
    }

    edit(id: number): void {
        this.router.navigate(['goods-shipment/from', id]);
    }
}
