import { describe, it, expect } from 'vitest';
import {
    formatCurrency,
    getTimeSlotLabel,
    getBookingStatusLabel,
    cn
} from './utils';

describe('utils', () => {
    describe('formatCurrency', () => {
        it('should format amount as CHF by default', () => {
            // Using a regex because of potential non-breaking spaces and locale differences in test environment
            expect(formatCurrency(100)).toMatch(/100[.,]00\s+CHF/);
        });

        it('should format with different currency', () => {
            expect(formatCurrency(100, 'EUR')).toMatch(/100[.,]00\s+€/);
        });
    });

    describe('getTimeSlotLabel', () => {
        it('should return correct labels for slots', () => {
            expect(getTimeSlotLabel('MORNING')).toBe('Matin (8h-12h)');
            expect(getTimeSlotLabel('AFTERNOON')).toBe('Après-midi (12h-17h)');
            expect(getTimeSlotLabel('EVENING')).toBe('Soir (17h-21h)');
        });

        it('should return the slot itself if not found', () => {
            expect(getTimeSlotLabel('NIGHT')).toBe('NIGHT');
        });
    });

    describe('getBookingStatusLabel', () => {
        it('should return correct labels for statuses', () => {
            expect(getBookingStatusLabel('REQUESTED')).toBe('En attente');
            expect(getBookingStatusLabel('COMPLETED')).toBe('Terminée');
        });
    });

    describe('cn', () => {
        it('should merge tailwind classes', () => {
            expect(cn('px-2', 'py-2')).toBe('px-2 py-2');
            expect(cn('px-2 py-2', 'px-4')).toBe('py-2 px-4');
        });
    });
});
