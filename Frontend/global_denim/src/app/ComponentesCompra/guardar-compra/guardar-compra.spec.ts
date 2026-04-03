import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GuardarCompra } from './guardar-compra';

describe('GuardarCompra', () => {
  let component: GuardarCompra;
  let fixture: ComponentFixture<GuardarCompra>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [GuardarCompra],
    }).compileComponents();

    fixture = TestBed.createComponent(GuardarCompra);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
