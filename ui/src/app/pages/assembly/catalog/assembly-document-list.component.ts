import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { TableModule } from 'primeng/table';
import { TagModule } from 'primeng/tag';
import { ButtonModule } from 'primeng/button';
import { AssemblyDocumentService } from '../../service/assembly-document.service';
import { AssemblyDocumentDto } from 'src/interfaces/assembly-document.model';

@Component({
    standalone: true,
    selector: 'app-assembly-document-list',
    templateUrl: './assembly-document-list.component.html',
    styleUrls: ['./assembly-document-list.component.css'],
    imports: [
        CommonModule,
        RouterModule,
        TableModule,
        TagModule,
        ButtonModule
    ]
})
export class AssemblyDocumentListComponent implements OnInit {
    documents: AssemblyDocumentDto[] = [];
    warehouses: { label: string; value: number }[] = [
        { label: 'Склад №1', value: 1 },
        { label: 'Склад №2', value: 2 }
    ];

    constructor(private service: AssemblyDocumentService) {}

    ngOnInit(): void {
        this.service.getAll().subscribe(docs => {
            this.documents = docs;
        });
    }

    getWarehouseLabel(id: number): string {
        return this.warehouses.find(w => w.value === id)?.label ?? `ID ${id}`;
    }
}
