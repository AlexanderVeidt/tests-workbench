import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule, Router } from '@angular/router';
import { DisassemblyDocumentService } from '../../service/disassembly-document.service';
import { DisassemblyDocumentDto } from 'src/interfaces/disassembly-document.model';
import { TableModule } from 'primeng/table';
import { ButtonModule } from 'primeng/button';
import { TagModule } from 'primeng/tag';

@Component({
    standalone: true,
    selector: 'app-disassembly-document-list',
    templateUrl: './disassembly-document-list.component.html',
    styleUrls: ['./disassembly-document-list.component.css'],
    imports: [
        CommonModule,
        RouterModule,
        TableModule,
        ButtonModule,
        TagModule
    ]
})
export class DisassemblyDocumentListComponent implements OnInit {
    documents: DisassemblyDocumentDto[] = [];

    constructor(
        private service: DisassemblyDocumentService,
        private router: Router
    ) {}

    ngOnInit(): void {
        this.service.getAll().subscribe(docs => {
            this.documents = docs;
        });
    }

    open(id: number): void {
        this.router.navigate(['/pages/disassembly', id]);
    }

    create(): void {
        this.router.navigate(['/pages/disassembly', 0]);
    }

    delete(id: number): void {
        this.service.delete(id).subscribe(() => {
            this.documents = this.documents.filter(d => d.id !== id);
        });
    }
}
