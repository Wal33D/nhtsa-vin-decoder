#!/usr/bin/env python3
"""Checks for the offline WMI database (NHTSA vPIC 2026-12 import)."""

from python.wmi_database import WMIDatabase


def test_wmi_database():
    assert len(WMIDatabase.WMI_MAP) == 4615
    assert WMIDatabase.get_manufacturer('1HGCM82633A004352') == 'Honda'
    assert WMIDatabase.get_manufacturer('JH4KA7532PC000000') == 'Acura'
    assert WMIDatabase.get_manufacturer('5TDKZ3DC9HS123456') == 'Toyota'
    assert WMIDatabase.get_manufacturer('WDDHF8HB1CA000000') == 'Mercedes-Benz'
    assert WMIDatabase.get_manufacturer('3N1AB6APXAL618530') == 'Nissan'
    assert WMIDatabase.get_manufacturer('ZZZ') == 'Unknown'
    assert WMIDatabase.is_supported('1HGCM82633A004352')
    assert not WMIDatabase.is_supported('ZZZ')
    print('WMIDatabaseTest: passed')


if __name__ == '__main__':
    test_wmi_database()
