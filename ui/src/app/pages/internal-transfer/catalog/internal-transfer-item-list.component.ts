import { Component, Input, OnInit } from '@angular/core';
import { InternalTransferItemService } from '../../service/internal-transfer-item.service';
import { InternalTransferItemDto } from 'src/interfaces/internal-transfer-item.model';
import { CommonModule } from '@angular/common';
import { TableModule } from 'primeng/table';
import { ButtonModule } from 'primeng/button';

@Component({
    standalone: true,
    selector: 'app-internal-transfer-item-list',
    templateUrl: './internal-transfer-item-list.component.html',
    styleUrls: ['./internal-transfer-item-list.component.css'],
    imports: [
        CommonModule,
        TableModule,
        ButtonModule
    ]
})
export class InternalTransferItemListComponent implements OnInit {
    @Input() documentId!: number;

    items: InternalTransferItemDto[] = [];
    loading = false;

    constructor(private itemService: InternalTransferItemService) {}

    ngOnInit(): void {
        if (this.documentId) {
            this.loadItems();
        }
    }

    loadItems(): void {
        this.loading = true;
        this.itemService.getByDocument(this.documentId).subscribe({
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
        if (!confirm('Удалить позицию?')) return;
        this.itemService.delete(id).subscribe(() => {
            this.items = this.items.filter(item => item.id !== id);
        });
    }
}
