import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AddTimesheet } from './add-timesheet';

describe('AddTimesheet', () => {
  let component: AddTimesheet;
  let fixture: ComponentFixture<AddTimesheet>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddTimesheet]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AddTimesheet);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
