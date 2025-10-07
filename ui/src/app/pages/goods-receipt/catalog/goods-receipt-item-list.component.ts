import { Component, OnInit } from '@angular/core';
import { GoodsReceiptItemService } from '../../service/goods-receipt-item.service';
import { GoodsReceiptItem } from '../../../../interfaces/goods-receipt-item.model';
import {CommonModule} from "@angular/common";
import {TableModule} from "primeng/table";
import {TagModule} from "primeng/tag";
import {ButtonModule} from "primeng/button";
import {RouterModule} from "@angular/router";

@Component({
    standalone: true,
    selector: 'app-goods-receipt-item-list',
    imports: [
        CommonModule,
        TableModule,
        TagModule,
        ButtonModule,
        RouterModule
    ],
    templateUrl: './goods-receipt-item-list.component.html',
    styleUrls: ['./goods-receipt-item-list.component.css']
})
export class GoodsReceiptItemListComponent implements OnInit {
    items: GoodsReceiptItem[] = [];
    loading = false;

    constructor(private itemService: GoodsReceiptItemService) {}

    ngOnInit(): void {
        this.loadItems();
    }

    loadItems(): void {
        this.loading = true;
        this.itemService.getAll().subscribe({
            next: (data) => {
                this.items = data;
                this.loading = false;
            },
            error: () => {
                this.loading = false;
            }
        });
    }

    deleteItem(id: number): void {
        if (!confirm('Удалить элемент?')) return;
        this.itemService.delete(id).subscribe(() => {
            this.items = this.items.filter(item => item.id !== id);
        });
    }
}
