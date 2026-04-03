import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EliminarCompra } from './eliminar-compra';

describe('EliminarCompra', () => {
  let component: EliminarCompra;
  let fixture: ComponentFixture<EliminarCompra>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EliminarCompra],
    }).compileComponents();

    fixture = TestBed.createComponent(EliminarCompra);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
