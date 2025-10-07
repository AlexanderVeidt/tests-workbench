import {Component, Input, OnInit} from "@angular/core";
import {GoodsShipmentDocument} from "../../../../interfaces/goods-shipment-document.model";
import {GoodsShipmentDocumentService} from "@/pages/service/goods-shipment-document.service";
import {Button, ButtonModule} from "primeng/button";
import {TableModule} from "primeng/table";
import {FormsModule} from "@angular/forms";
import {InputText} from "primeng/inputtext";
import {AutoCompleteModule} from "primeng/autocomplete";
import {ActivatedRoute, RouterModule} from '@angular/router';
import {GoodsShipmentItem} from "../../../../interfaces/goods-shipment-item.model";
import {CommonModule} from "@angular/common";
import {TagModule} from "primeng/tag";


@Component({
    standalone: true,
    selector: 'app-goods-shipment-document-form',
    templateUrl: './goods-shipment-document-form.component.html',
    imports: [
        CommonModule,
        Button,
        FormsModule,
        TableModule,
        TagModule,
        ButtonModule,
        RouterModule,
        InputText,
        AutoCompleteModule
    ],
    styleUrls: ['./goods-shipment-document-form.component.css']
})
export class GoodsShipmentDocumentFormComponent implements OnInit {

    @Input() documentId?: number;
    document: GoodsShipmentDocument = {
        id: 0,
        documentDate: '',
        documentNumber: '',
        contractorId: 0,
        contractId: 0,
        warehouseId: 0,
        posted: false,
        items: []
    };

    constructor(private service: GoodsShipmentDocumentService, private route: ActivatedRoute) {}

    ngOnInit(): void {
        const idParam = this.route.snapshot.paramMap.get('id');
        if (idParam !== null) {
            this.documentId = Number(idParam);
            this.service.getById(this.documentId).subscribe(doc => this.document = doc);
        } else {
            this.document = this.createEmptyDocument();
        }
    }


    save(): void {
        if (this.documentId) {
            this.service.updateAndReturn(this.documentId, this.document).subscribe(result => {
                this.document = result;
            });
        } else {
            this.service.create(this.document).subscribe(id => {
                this.document.id = id;
            });
        }
    }

    addItem(): void {
        this.document.items.push({
            id: 0,
            productId: 0,
            quantity: '0',
            price: '0',
            amount: '0'
        });
    }

    removeItem(index: number): void {
        this.document.items.splice(index, 1);
    }

    post(): void {

        if (this.documentId !== undefined) {
            this.service.post(this.documentId).subscribe(() => {
                this.document.posted = true;
            });
        }
    }

    unpost(): void {
        if (this.documentId !== undefined) {
            this.service.unpost(this.documentId).subscribe(() => {
                this.document.posted = false;
            });
        }
    }


    private createEmptyDocument(): GoodsShipmentDocument {
        return {
            id: 0,
            documentDate: "",
            documentNumber: "",
            contractorId: 0,
            contractId: 0,
            warehouseId: 0,
            posted: false,
            items: []
        };
    }

}
