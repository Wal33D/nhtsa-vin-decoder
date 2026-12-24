package io.github.vindecoder.offline;

import java.util.HashMap;
import java.util.Map;

/**
 * World Manufacturer Identifier (WMI) Database
 *
 * Comprehensive offline database of VIN manufacturer codes
 * Synchronized with Python implementation: 4615 manufacturer codes (NHTSA vPIC 2026-12)
 *
 * @author Wal33D
 */
public class WMIDatabase {

    private static final Map<String, String> WMI_MAP = new HashMap<>();
    private static final Map<Character, String> REGION_MAP = new HashMap<>();

    static {
        initializeRegions();
        initializeWMI();
    }

    private static void initializeRegions() {
        REGION_MAP.clear();
        // Grouped regional mapping by first character of VIN
        // North America
        REGION_MAP.put('1', "North America");
        REGION_MAP.put('2', "North America");
        REGION_MAP.put('3', "North America");
        REGION_MAP.put('4', "North America");
        REGION_MAP.put('5', "North America");
        // Oceania
        REGION_MAP.put('6', "Oceania");
        REGION_MAP.put('7', "Oceania");
        // South America
        REGION_MAP.put('8', "South America");
        REGION_MAP.put('9', "South America");
        // Africa (A-H)
        REGION_MAP.put('A', "Africa");
        REGION_MAP.put('B', "Africa");
        REGION_MAP.put('C', "Africa");
        REGION_MAP.put('D', "Africa");
        REGION_MAP.put('E', "Africa");
        REGION_MAP.put('F', "Africa");
        REGION_MAP.put('G', "Africa");
        REGION_MAP.put('H', "Africa");
        // Asia (J-R)
        REGION_MAP.put('J', "Asia");
        REGION_MAP.put('K', "Asia");
        REGION_MAP.put('L', "Asia");
        REGION_MAP.put('M', "Asia");
        REGION_MAP.put('N', "Asia");
        REGION_MAP.put('P', "Asia");
        REGION_MAP.put('R', "Asia");
        // Europe (S-Z)
        REGION_MAP.put('S', "Europe");
        REGION_MAP.put('T', "Europe");
        REGION_MAP.put('U', "Europe");
        REGION_MAP.put('V', "Europe");
        REGION_MAP.put('W', "Europe");
        REGION_MAP.put('X', "Europe");
        REGION_MAP.put('Y', "Europe");
        REGION_MAP.put('Z', "Europe");
    }

    private static void initializeWMI() {
        WMI_MAP.clear();
        // Total WMI codes: 4615 (NHTSA vPIC 2026-12 + previous entries)
        initWMI0();
        initWMI1();
        initWMI2();
        initWMI3();
        initWMI4();
        initWMI5();
        initWMI6();
        initWMI7();
        initWMI8();
        initWMI9();
        initWMI10();
        initWMI11();
    }

    private static void initWMI0() {
            // 17 Creek Enterprises (1 codes)
            WMI_MAP.put("7F5", "17 Creek Enterprises");
            // 1st Choice Manufacturing INC (1 codes)
            WMI_MAP.put("16U", "1st Choice Manufacturing INC");
            // 3&1 Enterprises, LLC Dba Impact Trailers (1 codes)
            WMI_MAP.put("7HL", "3&1 Enterprises, LLC Dba Impact Trailers");
            // 4 W  (1 codes)
            WMI_MAP.put("7R8", "4 W ");
            // 4-Star Trailers Inc. (1 codes)
            WMI_MAP.put("4FK", "4-Star Trailers Inc.");
            // 4l Trailers (1 codes)
            WMI_MAP.put("7PT", "4l Trailers");
            // 5 Starr Trailer Company, INC (1 codes)
            WMI_MAP.put("1WE", "5 Starr Trailer Company, INC");
            // 79bike (1 codes)
            WMI_MAP.put("H3Y", "79bike");
            // A & F Trailer Mfg INC (1 codes)
            WMI_MAP.put("1WH", "A & F Trailer Mfg INC");
            // A Smith Gt Bentley (1 codes)
            WMI_MAP.put("SVS", "A Smith Gt Bentley");
            // A Team Trailers, Ltd. (1 codes)
            WMI_MAP.put("5KS", "A Team Trailers, Ltd.");
            // A Trinity Trailer (1 codes)
            WMI_MAP.put("505", "A Trinity Trailer");
            // A&m Trailer LLC (1 codes)
            WMI_MAP.put("7YK", "A&m Trailer LLC");
            // A-1 Custom Trailer Aka Tow Master (1 codes)
            WMI_MAP.put("5HN", "A-1 Custom Trailer Aka Tow Master");
            // A-1 Hitch & Trailer Sales, Inc. (1 codes)
            WMI_MAP.put("455", "A-1 Hitch & Trailer Sales, Inc.");
            // A.s.c. (1 codes)
            WMI_MAP.put("4SC", "A.s.c.");
            // Aa Screen Supply (1 codes)
            WMI_MAP.put("5A0", "Aa Screen Supply");
            // Aa Welding (1 codes)
            WMI_MAP.put("1UF", "Aa Welding");
            // Abba Trailers LLC (1 codes)
            WMI_MAP.put("7S6", "Abba Trailers LLC");
            // Abi Caravans LTD (1 codes)
            WMI_MAP.put("SC0", "Abi Caravans LTD");
            // Abu (1 codes)
            WMI_MAP.put("4UG", "Abu");
            // Aci (1 codes)
            WMI_MAP.put("7JW", "Aci");
            // Activev LLC (1 codes)
            WMI_MAP.put("7W8", "Activev LLC");
            // Activmo Auto (1 codes)
            WMI_MAP.put("A5L", "Activmo Auto");
            // Acura (10 codes)
            WMI_MAP.put("19U", "Acura");
            WMI_MAP.put("19V", "Acura");
            WMI_MAP.put("2HH", "Acura");
            WMI_MAP.put("2HN", "Acura");
            WMI_MAP.put("2HU", "Acura");
            WMI_MAP.put("4W5", "Acura");
            WMI_MAP.put("5FS", "Acura");
            WMI_MAP.put("5J8", "Acura");
            WMI_MAP.put("5KC", "Acura");
            WMI_MAP.put("JH4", "Acura");
            // Adam Trailers (1 codes)
            WMI_MAP.put("5CL", "Adam Trailers");
            // Adly (1 codes)
            WMI_MAP.put("RFL", "Adly");
            // Advance (4 codes)
            WMI_MAP.put("2AE", "Advance");
            WMI_MAP.put("2AP", "Advance");
            WMI_MAP.put("3JH", "Advance");
            WMI_MAP.put("72K", "Advance");
            // Advanced EV (1 codes)
            WMI_MAP.put("7LW", "Advanced EV");
            // Advanced Trailer Manufacturing (1 codes)
            WMI_MAP.put("1SP", "Advanced Trailer Manufacturing");
            // Adventure (1 codes)
            WMI_MAP.put("7W2", "Adventure");
            // Aero Motors (1 codes)
            WMI_MAP.put("7FB", "Aero Motors");
            // Aero Motorsports (1 codes)
            WMI_MAP.put("RKP", "Aero Motorsports");
            // Aero Trailers (1 codes)
            WMI_MAP.put("7PU", "Aero Trailers");
            // Ag Spray Equipment (1 codes)
            WMI_MAP.put("52Y", "Ag Spray Equipment");
            // Aga Gas Central, INC (1 codes)
            WMI_MAP.put("495", "Aga Gas Central, INC");
            // Ai Trailers (1 codes)
            WMI_MAP.put("3F7", "Ai Trailers");
            // Air-Tow Trailers (1 codes)
            WMI_MAP.put("7VA", "Air-Tow Trailers");
            // Airstream (3 codes)
            WMI_MAP.put("1SC", "Airstream");
            WMI_MAP.put("1SM", "Airstream");
            WMI_MAP.put("1ST", "Airstream");
            // Airstream Inc. (3 codes)
            WMI_MAP.put("1AB", "Airstream Inc.");
            WMI_MAP.put("45Z", "Airstream Inc.");
            WMI_MAP.put("4UJ", "Airstream Inc.");
            // Aixam (1 codes)
            WMI_MAP.put("VFU", "Aixam");
            // Aky (1 codes)
            WMI_MAP.put("7SC", "Aky");
            // Alcom LLC (1 codes)
            WMI_MAP.put("5WF", "Alcom LLC");
            // Alexander Dennis (2 codes)
            WMI_MAP.put("SFD", "Alexander Dennis");
            WMI_MAP.put("SFE", "Alexander Dennis");
            // Alfa Cargo LLC (1 codes)
            WMI_MAP.put("7LX", "Alfa Cargo LLC");
            // Alfa Romeo (18 codes)
            WMI_MAP.put("ZAA", "Alfa Romeo");
            WMI_MAP.put("ZAE", "Alfa Romeo");
            WMI_MAP.put("ZAF", "Alfa Romeo");
            WMI_MAP.put("ZAG", "Alfa Romeo");
            WMI_MAP.put("ZAH", "Alfa Romeo");
            WMI_MAP.put("ZAJ", "Alfa Romeo");
            WMI_MAP.put("ZAK", "Alfa Romeo");
            WMI_MAP.put("ZAL", "Alfa Romeo");
            WMI_MAP.put("ZAP", "Alfa Romeo");
            WMI_MAP.put("ZAR", "Alfa Romeo");
            WMI_MAP.put("ZAS", "Alfa Romeo");
            WMI_MAP.put("ZAT", "Alfa Romeo");
            WMI_MAP.put("ZAU", "Alfa Romeo");
            WMI_MAP.put("ZAV", "Alfa Romeo");
            WMI_MAP.put("ZAW", "Alfa Romeo");
            WMI_MAP.put("ZAX", "Alfa Romeo");
            WMI_MAP.put("ZAY", "Alfa Romeo");
            WMI_MAP.put("ZAZ", "Alfa Romeo");
            // Aliner (1 codes)
            WMI_MAP.put("7G5", "Aliner");
            // All About Trailers (1 codes)
            WMI_MAP.put("5T0", "All About Trailers");
            // All Out Custom Trailers & Fabrication (1 codes)
            WMI_MAP.put("7X0", "All Out Custom Trailers & Fabrication");
            // All Star Solutions (1 codes)
            WMI_MAP.put("7GT", "All Star Solutions");
            // All World Trailers LLC (1 codes)
            WMI_MAP.put("7UE", "All World Trailers LLC");
            // Allbetter (1 codes)
            WMI_MAP.put("R8M", "Allbetter");
            // Alliance North America, INC (1 codes)
            WMI_MAP.put("7H6", "Alliance North America, INC");
            // Alliance RV (1 codes)
            WMI_MAP.put("7M5", "Alliance RV");
            // Allmand Bros, Inc. (1 codes)
            WMI_MAP.put("5AE", "Allmand Bros, Inc.");
            // Alloy (1 codes)
            WMI_MAP.put("1AL", "Alloy");
            // Allroad (1 codes)
            WMI_MAP.put("H1N", "Allroad");
            // Almar Manufacturing (1 codes)
            WMI_MAP.put("4MK", "Almar Manufacturing");
            // Alpha Products International (1 codes)
            WMI_MAP.put("5XW", "Alpha Products International");
            // Alpine (1 codes)
            WMI_MAP.put("VFA", "Alpine");
            // Alta (1 codes)
            WMI_MAP.put("56P", "Alta");
            // Altec (1 codes)
            WMI_MAP.put("5WD", "Altec");
            // Altec Industries, Inc. (1 codes)
            WMI_MAP.put("4HA", "Altec Industries, Inc.");
            // Altis (1 codes)
            WMI_MAP.put("A6A", "Altis");
            // Aluma (1 codes)
            WMI_MAP.put("1YG", "Aluma");
            // Aluminum Trailer Co. (1 codes)
            WMI_MAP.put("5JX", "Aluminum Trailer Co.");
            // Am General (1 codes)
            WMI_MAP.put("57W", "Am General");
            // Amacsa (1 codes)
            WMI_MAP.put("3DC", "Amacsa");
            // Ameratrail (1 codes)
            WMI_MAP.put("4DJ", "Ameratrail");
            // American Bos Corp (1 codes)
            WMI_MAP.put("185", "American Bos Corp");
            // American Eagle Trailers Inc. (1 codes)
            WMI_MAP.put("4ME", "American Eagle Trailers Inc.");
            // American Electric Vehicle Company, LLC (1 codes)
            WMI_MAP.put("5VF", "American Electric Vehicle Company, LLC");
            // American Hauler (2 codes)
            WMI_MAP.put("5N6", "American Hauler");
            WMI_MAP.put("7HB", "American Hauler");
            // American Ironhorse (1 codes)
            WMI_MAP.put("50Y", "American Ironhorse");
            // American Ironhorse Motorcycles (1 codes)
            WMI_MAP.put("5L5", "American Ironhorse Motorcycles");
            // American Lafrance (3 codes)
            WMI_MAP.put("1AF", "American Lafrance");
            WMI_MAP.put("4Z3", "American Lafrance");
            WMI_MAP.put("5SX", "American Lafrance");
            // American Landmaster (1 codes)
            WMI_MAP.put("7NK", "American Landmaster");
            // American Lifan (1 codes)
            WMI_MAP.put("7LN", "American Lifan");
            // American Made Chassis (1 codes)
            WMI_MAP.put("7RG", "American Made Chassis");
            // American Manufacturing Operations, Inc. (1 codes)
            WMI_MAP.put("7FN", "American Manufacturing Operations, Inc.");
            // American Motors (2 codes)
            WMI_MAP.put("1AC", "American Motors");
            WMI_MAP.put("1AM", "American Motors");
            // American Performance Technologies (1 codes)
            WMI_MAP.put("5ZK", "American Performance Technologies");
            // American Road Trailers (1 codes)
            WMI_MAP.put("44V", "American Road Trailers");
            // American Sportworks (1 codes)
            WMI_MAP.put("5YX", "American Sportworks");
            // American Tote (1 codes)
            WMI_MAP.put("4ER", "American Tote");
            // American Trailers (1 codes)
            WMI_MAP.put("3AW", "American Trailers");
            // American Travel Systems, Inc. (1 codes)
            WMI_MAP.put("45E", "American Travel Systems, Inc.");
            // Ameriquip (1 codes)
            WMI_MAP.put("4F6", "Ameriquip");
            // Ameritrail, Inc. (1 codes)
            WMI_MAP.put("17Y", "Ameritrail, Inc.");
            // Amida (1 codes)
            WMI_MAP.put("728", "Amida");
            // Amo (1 codes)
            WMI_MAP.put("R6U", "Amo");
            // Amp Motor Vehicles (1 codes)
            WMI_MAP.put("52E", "Amp Motor Vehicles");
            // Ampere (1 codes)
            WMI_MAP.put("7J1", "Ampere");
            // Amphibian Boat Trailers, Inc. (1 codes)
            WMI_MAP.put("5HK", "Amphibian Boat Trailers, Inc.");
            // Amrad Products And Supply Company, Inc. (1 codes)
            WMI_MAP.put("4L7", "Amrad Products And Supply Company, Inc.");
            // Ams (1 codes)
            WMI_MAP.put("13E", "Ams");
            // Anchi (1 codes)
            WMI_MAP.put("R75", "Anchi");
            // Anderson Mfg. (1 codes)
            WMI_MAP.put("4YN", "Anderson Mfg.");
            // Anhui Ankai (1 codes)
            WMI_MAP.put("LA8", "Anhui Ankai");
            // Anlie (1 codes)
            WMI_MAP.put("H0D", "Anlie");
            // Anvil Trailer (1 codes)
            WMI_MAP.put("7FY", "Anvil Trailer");
            // Aodes (2 codes)
            WMI_MAP.put("H0J", "Aodes");
            WMI_MAP.put("RX4", "Aodes");
            // Apa (1 codes)
            WMI_MAP.put("4XV", "Apa");
            // Apache (1 codes)
            WMI_MAP.put("1V8", "Apache");
            // Apache Trailer (1 codes)
            WMI_MAP.put("5JR", "Apache Trailer");
            // Apex Motor (2 codes)
            WMI_MAP.put("5YL", "Apex Motor");
            WMI_MAP.put("RG1", "Apex Motor");
            // Apex Trailers (1 codes)
            WMI_MAP.put("3FX", "Apex Trailers");
            // Aplus Trailers (1 codes)
            WMI_MAP.put("502", "Aplus Trailers");
            // Apogee Trailers (1 codes)
            WMI_MAP.put("2LE", "Apogee Trailers");
            // Apollo (1 codes)
            WMI_MAP.put("L08", "Apollo");
            // Appalachian Trailer Sales (1 codes)
            WMI_MAP.put("541", "Appalachian Trailer Sales");
            // Appalachian Trailers Inc. (2 codes)
            WMI_MAP.put("5Z5", "Appalachian Trailers Inc.");
            WMI_MAP.put("7SG", "Appalachian Trailers Inc.");
            // Applequist Manufacturing, Inc. (1 codes)
            WMI_MAP.put("7LU", "Applequist Manufacturing, Inc.");
            // Aprilia (3 codes)
            WMI_MAP.put("ZD4", "Aprilia");
            WMI_MAP.put("ZDS", "Aprilia");
            WMI_MAP.put("ZL0", "Aprilia");
            // Aptera Motors (1 codes)
            WMI_MAP.put("5WT", "Aptera Motors");
            // Arabian Metal Industries Ltd. (1 codes)
            WMI_MAP.put("RTJ", "Arabian Metal Industries Ltd.");
            // Arb (1 codes)
            WMI_MAP.put("6RH", "Arb");
            // Arc Line Manufacturing LLC (1 codes)
            WMI_MAP.put("7RW", "Arc Line Manufacturing LLC");
            // Arcas Trailer (1 codes)
            WMI_MAP.put("V6E", "Arcas Trailer");
            // Arch Cargo Trailers (1 codes)
            WMI_MAP.put("7FE", "Arch Cargo Trailers");
            // Arcimoto (1 codes)
            WMI_MAP.put("7F7", "Arcimoto");
            // Argo Trailers Ga (1 codes)
            WMI_MAP.put("7SK", "Argo Trailers Ga");
            // Ariel One, INC (1 codes)
            WMI_MAP.put("72U", "Ariel One, INC");
            // Aries EV (1 codes)
            WMI_MAP.put("73C", "Aries EV");
            // Ariic (1 codes)
            WMI_MAP.put("LYZ", "Ariic");
            // Arising Industries, INC (1 codes)
            WMI_MAP.put("5YC", "Arising Industries, INC");
            // Arizona Trailer Manufacturing (1 codes)
            WMI_MAP.put("5J3", "Arizona Trailer Manufacturing");
            // Arkansas Boats LLC (1 codes)
            WMI_MAP.put("458", "Arkansas Boats LLC");
            // Armor Chassis (1 codes)
            WMI_MAP.put("5AX", "Armor Chassis");
            // Armor Lite Trailer (1 codes)
            WMI_MAP.put("56E", "Armor Lite Trailer");
            // Armorteck (1 codes)
            WMI_MAP.put("2DG", "Armorteck");
            // Armstrong Trailer Products, Inc. (1 codes)
            WMI_MAP.put("5JA", "Armstrong Trailer Products, Inc.");
            // Arnold Machine (1 codes)
            WMI_MAP.put("584", "Arnold Machine");
            // Aro Sa (1 codes)
            WMI_MAP.put("UU3", "Aro Sa");
            // Art Roll Tech (1 codes)
            WMI_MAP.put("1A0", "Art Roll Tech");
            // Ashok Leyland (1 codes)
            WMI_MAP.put("MB1", "Ashok Leyland");
            // Aston Martin (3 codes)
            WMI_MAP.put("SCF", "Aston Martin");
            WMI_MAP.put("SCH", "Aston Martin");
            WMI_MAP.put("SD7", "Aston Martin");
            // Astur N.c. Tooling, INC (1 codes)
            WMI_MAP.put("5EU", "Astur N.c. Tooling, INC");
            // Atec Aanhangwagens (1 codes)
            WMI_MAP.put("XMK", "Atec Aanhangwagens");
            // Atk (1 codes)
            WMI_MAP.put("4MA", "Atk");
            // Atlant (1 codes)
            WMI_MAP.put("R62", "Atlant");
            // Atlas (vexas Corp) (1 codes)
            WMI_MAP.put("7WS", "Atlas (vexas Corp)");
            // Atlas Copco (2 codes)
            WMI_MAP.put("450", "Atlas Copco");
            WMI_MAP.put("YA3", "Atlas Copco");
            // Atlas Specialty Products (1 codes)
            WMI_MAP.put("5HC", "Atlas Specialty Products");
            // Atro (1 codes)
            WMI_MAP.put("3EL", "Atro");
            // Audi (37 codes)
            WMI_MAP.put("3AB", "Audi");
            WMI_MAP.put("6AB", "Audi");
            WMI_MAP.put("93U", "Audi");
            WMI_MAP.put("93V", "Audi");
            WMI_MAP.put("99A", "Audi");
            WMI_MAP.put("TRU", "Audi");
            WMI_MAP.put("VUB", "Audi");
            WMI_MAP.put("WA0", "Audi");
            WMI_MAP.put("WA1", "Audi");
            WMI_MAP.put("WA8", "Audi");
            WMI_MAP.put("WAB", "Audi");
            WMI_MAP.put("WAC", "Audi");
            WMI_MAP.put("WAD", "Audi");
            WMI_MAP.put("WAE", "Audi");
            WMI_MAP.put("WAF", "Audi");
            WMI_MAP.put("WAG", "Audi");
            WMI_MAP.put("WAH", "Audi");
            WMI_MAP.put("WAJ", "Audi");
            WMI_MAP.put("WAK", "Audi");
            WMI_MAP.put("WAL", "Audi");
            WMI_MAP.put("WAM", "Audi");
            WMI_MAP.put("WAN", "Audi");
            WMI_MAP.put("WAP", "Audi");
            WMI_MAP.put("WAR", "Audi");
            WMI_MAP.put("WAS", "Audi");
            WMI_MAP.put("WAT", "Audi");
            WMI_MAP.put("WAU", "Audi");
            WMI_MAP.put("WAV", "Audi");
            WMI_MAP.put("WAW", "Audi");
            WMI_MAP.put("WAX", "Audi");
            WMI_MAP.put("WAY", "Audi");
            WMI_MAP.put("WAZ", "Audi");
            WMI_MAP.put("WRU", "Audi");
            WMI_MAP.put("WU1", "Audi");
            WMI_MAP.put("WUA", "Audi");
            WMI_MAP.put("WUP", "Audi");
            WMI_MAP.put("WZA", "Audi");
            // Austin (1 codes)
            WMI_MAP.put("SAU", "Austin");
            // Austin Electric (1 codes)
            WMI_MAP.put("7J0", "Austin Electric");
            // Autobianchi (1 codes)
            WMI_MAP.put("ZA8", "Autobianchi");
            // Autocar (5 codes)
            WMI_MAP.put("1WA", "Autocar");
            WMI_MAP.put("1WB", "Autocar");
            WMI_MAP.put("1WD", "Autocar");
            WMI_MAP.put("5V4", "Autocar");
            WMI_MAP.put("5VC", "Autocar");
            // Autocar Industries (1 codes)
            WMI_MAP.put("516", "Autocar Industries");
            // Autocar LTD (1 codes)
            WMI_MAP.put("SJZ", "Autocar LTD");
            // Autovia (1 codes)
            WMI_MAP.put("VG1", "Autovia");
            // Autumncrest Enterprises LLC (1 codes)
            WMI_MAP.put("7R0", "Autumncrest Enterprises LLC");
            // Avanti (1 codes)
            WMI_MAP.put("12A", "Avanti");
            // Avanti Marine USA Inc. (1 codes)
            WMI_MAP.put("5EX", "Avanti Marine USA Inc.");
            // Avanti Motorcycles (1 codes)
            WMI_MAP.put("5SJ", "Avanti Motorcycles");
            // Aventura-X (1 codes)
            WMI_MAP.put("H2D", "Aventura-X");
            // Avera Motors (1 codes)
            WMI_MAP.put("53J", "Avera Motors");
            // AvtoVAZ (3 codes)
            WMI_MAP.put("X4A", "AvtoVAZ");
            WMI_MAP.put("X4X", "AvtoVAZ");
            WMI_MAP.put("XUE", "AvtoVAZ");
            // Aw Custom Trailer’s LLC (1 codes)
            WMI_MAP.put("7YG", "Aw Custom Trailer’s LLC");
            // Axiom RV (1 codes)
            WMI_MAP.put("72T", "Axiom RV");
            // Axis (1 codes)
            WMI_MAP.put("A6H", "Axis");
            // Azure Dynamic Inc. (1 codes)
            WMI_MAP.put("5R6", "Azure Dynamic Inc.");
            // Azure Dynamics (1 codes)
            WMI_MAP.put("537", "Azure Dynamics");
            // B & M Manufacturing (1 codes)
            WMI_MAP.put("19B", "B & M Manufacturing");
            // B & M Trailer Sales (1 codes)
            WMI_MAP.put("1JZ", "B & M Trailer Sales");
            // B & R Trailers (1 codes)
            WMI_MAP.put("5FL", "B & R Trailers");
            // B & T Manufacturing Dba Xtreme Trailer (1 codes)
            WMI_MAP.put("40G", "B & T Manufacturing Dba Xtreme Trailer");
            // B & W Trailers (1 codes)
            WMI_MAP.put("4SJ", "B & W Trailers");
            // B.e.s.t (1 codes)
            WMI_MAP.put("R8S", "B.e.s.t");
            // BAW (1 codes)
            WMI_MAP.put("LYX", "BAW");
            // BMW (44 codes)
            WMI_MAP.put("3MF", "BMW");
            WMI_MAP.put("3MW", "BMW");
            WMI_MAP.put("4US", "BMW");
            WMI_MAP.put("4UZ", "BMW");
            WMI_MAP.put("5UM", "BMW");
            WMI_MAP.put("5UX", "BMW");
            WMI_MAP.put("98M", "BMW");
            WMI_MAP.put("LBE", "BMW");
            WMI_MAP.put("LBM", "BMW");
            WMI_MAP.put("LBV", "BMW");
            WMI_MAP.put("MBU", "BMW");
            WMI_MAP.put("WB1", "BMW");
            WMI_MAP.put("WB2", "BMW");
            WMI_MAP.put("WB3", "BMW");
            WMI_MAP.put("WB4", "BMW");
            WMI_MAP.put("WB5", "BMW");
            WMI_MAP.put("WB6", "BMW");
            WMI_MAP.put("WB7", "BMW");
            WMI_MAP.put("WB8", "BMW");
            WMI_MAP.put("WB9", "BMW");
            WMI_MAP.put("WBA", "BMW");
            WMI_MAP.put("WBB", "BMW");
            WMI_MAP.put("WBC", "BMW");
            WMI_MAP.put("WBD", "BMW");
            WMI_MAP.put("WBE", "BMW");
            WMI_MAP.put("WBF", "BMW");
            WMI_MAP.put("WBG", "BMW");
            WMI_MAP.put("WBH", "BMW");
            WMI_MAP.put("WBJ", "BMW");
            WMI_MAP.put("WBK", "BMW");
            WMI_MAP.put("WBL", "BMW");
            WMI_MAP.put("WBM", "BMW");
            WMI_MAP.put("WBN", "BMW");
            WMI_MAP.put("WBP", "BMW");
            WMI_MAP.put("WBR", "BMW");
            WMI_MAP.put("WBS", "BMW");
            WMI_MAP.put("WBT", "BMW");
            WMI_MAP.put("WBU", "BMW");
            WMI_MAP.put("WBV", "BMW");
            WMI_MAP.put("WBW", "BMW");
            WMI_MAP.put("WBX", "BMW");
            WMI_MAP.put("WBY", "BMW");
            WMI_MAP.put("WBZ", "BMW");
            WMI_MAP.put("XUW", "BMW");
            // BYD (7 codes)
            WMI_MAP.put("LB1", "BYD");
            WMI_MAP.put("LB4", "BYD");
            WMI_MAP.put("LC0", "BYD");
            WMI_MAP.put("LC6", "BYD");
            WMI_MAP.put("LGX", "BYD");
            WMI_MAP.put("LYB", "BYD");
            WMI_MAP.put("LYM", "BYD");
            // Back Porch Homes (1 codes)
            WMI_MAP.put("7P1", "Back Porch Homes");
            // Back Track Trailers (1 codes)
            WMI_MAP.put("5HE", "Back Track Trailers");
            // Bad Boy Enterprises (1 codes)
            WMI_MAP.put("52P", "Bad Boy Enterprises");
            // Bad Boy Inc. (1 codes)
            WMI_MAP.put("52F", "Bad Boy Inc.");
            // Badsey Bullet U.s.a, Inc. (1 codes)
            WMI_MAP.put("11Z", "Badsey Bullet U.s.a, Inc.");
            // Baggett's Trailer Connection (1 codes)
            WMI_MAP.put("5WP", "Baggett's Trailer Connection");
            // Bajaj (2 codes)
            WMI_MAP.put("MD0", "Bajaj");
            WMI_MAP.put("MD2", "Bajaj");
            // Bakkura Mobility (1 codes)
            WMI_MAP.put("520", "Bakkura Mobility");
            // Baldor Generators (1 codes)
            WMI_MAP.put("56L", "Baldor Generators");
            // Balko (1 codes)
            WMI_MAP.put("1BL", "Balko");
            // Bama Built Trailers (1 codes)
            WMI_MAP.put("7RY", "Bama Built Trailers");
            // Bandit Trailers, LLC (1 codes)
            WMI_MAP.put("7UN", "Bandit Trailers, LLC");
            // Banens (1 codes)
            WMI_MAP.put("3DB", "Banens");
            // Bar M Trailers (1 codes)
            WMI_MAP.put("7X7", "Bar M Trailers");
            // Barlow (1 codes)
            WMI_MAP.put("430", "Barlow");
            // Barnts Sales Company LLC (1 codes)
            WMI_MAP.put("7T6", "Barnts Sales Company LLC");
            // Baron Motorcycles, Inc. (1 codes)
            WMI_MAP.put("5P3", "Baron Motorcycles, Inc.");
            // Barrera (1 codes)
            WMI_MAP.put("3HK", "Barrera");
            // Barrett Trailers, LLC (1 codes)
            WMI_MAP.put("711", "Barrett Trailers, LLC");
            // Bb Buggies (1 codes)
            WMI_MAP.put("544", "Bb Buggies");
            // Bbk (1 codes)
            WMI_MAP.put("7GU", "Bbk");
            // Beall (2 codes)
            WMI_MAP.put("1BN", "Beall");
            WMI_MAP.put("7ZZ", "Beall");
            // Bear Trailer Manufacturing (1 codes)
            WMI_MAP.put("41Y", "Bear Trailer Manufacturing");
            // Bearcat (1 codes)
            WMI_MAP.put("4X3", "Bearcat");
            // Bearco (1 codes)
            WMI_MAP.put("2JB", "Bearco");
            // Beast Cargo LLC (1 codes)
            WMI_MAP.put("72Y", "Beast Cargo LLC");
            // Beck Trailer Manufacturing INC (1 codes)
            WMI_MAP.put("4LN", "Beck Trailer Manufacturing INC");
            // Beckenridge (2 codes)
            WMI_MAP.put("4R8", "Beckenridge");
            WMI_MAP.put("5DJ", "Beckenridge");
            // Behnke Enterprises (1 codes)
            WMI_MAP.put("4L5", "Behnke Enterprises");
            // Beijing (3 codes)
            WMI_MAP.put("LE4", "Beijing");
            WMI_MAP.put("LEN", "Beijing");
            WMI_MAP.put("LMB", "Beijing");
            // Beijing Hyundai (2 codes)
            WMI_MAP.put("LHB", "Beijing Hyundai");
            WMI_MAP.put("LHL", "Beijing Hyundai");
            // Bellwether / Premier (1 codes)
            WMI_MAP.put("7RR", "Bellwether / Premier");
            // Belmont Trailers (1 codes)
            WMI_MAP.put("50P", "Belmont Trailers");
            // Belshe Industries (1 codes)
            WMI_MAP.put("16J", "Belshe Industries");
            // Benchmark Trailers (1 codes)
            WMI_MAP.put("7M2", "Benchmark Trailers");
            // Benda (1 codes)
            WMI_MAP.put("H84", "Benda");
            // Bentley (3 codes)
            WMI_MAP.put("SCB", "Bentley");
            WMI_MAP.put("SJA", "Bentley");
            WMI_MAP.put("WCA", "Bentley");
            // Benzhou Vehicle Industry Group Co. (1 codes)
            WMI_MAP.put("LD5", "Benzhou Vehicle Industry Group Co.");
            // Bering Truck Corporation (1 codes)
            WMI_MAP.put("5BT", "Bering Truck Corporation");
            // Bernier Trailer (1 codes)
            WMI_MAP.put("7N2", "Bernier Trailer");
            // Bertolini (1 codes)
            WMI_MAP.put("1OY", "Bertolini");
            // Best Aluminum Striping Equipment (1 codes)
            WMI_MAP.put("7PY", "Best Aluminum Striping Equipment");
            // Bestrailers (1 codes)
            WMI_MAP.put("13U", "Bestrailers");
            // Beta (1 codes)
            WMI_MAP.put("ZD3", "Beta");
            // Bethany Welding Inc. (1 codes)
            WMI_MAP.put("41G", "Bethany Welding Inc.");
            // Better Built Trailers (1 codes)
            WMI_MAP.put("4MN", "Better Built Trailers");
            // Beway Brand (1 codes)
            WMI_MAP.put("9VB", "Beway Brand");
            // Big A Mfg. (1 codes)
            WMI_MAP.put("5KP", "Big A Mfg.");
            // Big Boy (1 codes)
            WMI_MAP.put("7S5", "Big Boy");
            // Big Bubba's Trailer Sales (1 codes)
            WMI_MAP.put("5F7", "Big Bubba's Trailer Sales");
            // Big Dog Motorcycles (1 codes)
            WMI_MAP.put("5J1", "Big Dog Motorcycles");
            // Big Dog Trailer Mfg (1 codes)
            WMI_MAP.put("4M6", "Big Dog Trailer Mfg");
            // Big Tex (1 codes)
            WMI_MAP.put("16V", "Big Tex");
            // Bigfoot Industries (2010) Inc. (1 codes)
            WMI_MAP.put("2GX", "Bigfoot Industries (2010) Inc.");
    }

    private static void initWMI1() {
            // Bighorn (2 codes)
            WMI_MAP.put("1UJ", "Bighorn");
            WMI_MAP.put("5SF", "Bighorn");
            // Biketoo (1 codes)
            WMI_MAP.put("56A", "Biketoo");
            // Bil-Jax (1 codes)
            WMI_MAP.put("5CU", "Bil-Jax");
            // Bimota (2 codes)
            WMI_MAP.put("ZEF", "Bimota");
            WMI_MAP.put("ZRP", "Bimota");
            // Bintelli (1 codes)
            WMI_MAP.put("7R3", "Bintelli");
            // Bison Coach (1 codes)
            WMI_MAP.put("51Y", "Bison Coach");
            // Bison Trailers (1 codes)
            WMI_MAP.put("7MH", "Bison Trailers");
            // Black Hawk (1 codes)
            WMI_MAP.put("4YK", "Black Hawk");
            // Black Hawk Trailer Corporation (1 codes)
            WMI_MAP.put("7XH", "Black Hawk Trailer Corporation");
            // Black Iron Products (1 codes)
            WMI_MAP.put("71F", "Black Iron Products");
            // Black Rhino Trailers (1 codes)
            WMI_MAP.put("7N0", "Black Rhino Trailers");
            // Blackrock Trailers Corporation (1 codes)
            WMI_MAP.put("5P5", "Blackrock Trailers Corporation");
            // Blazer (1 codes)
            WMI_MAP.put("7UB", "Blazer");
            // Blue Arc (1 codes)
            WMI_MAP.put("7SU", "Blue Arc");
            // Blue Bird (4 codes)
            WMI_MAP.put("1BA", "Blue Bird");
            WMI_MAP.put("1BB", "Blue Bird");
            WMI_MAP.put("1BC", "Blue Bird");
            WMI_MAP.put("1BD", "Blue Bird");
            // Bluecar (1 codes)
            WMI_MAP.put("VL4", "Bluecar");
            // Bnm Trailer Sales (1 codes)
            WMI_MAP.put("7H5", "Bnm Trailer Sales");
            // Boatmate Trailers (1 codes)
            WMI_MAP.put("5A7", "Boatmate Trailers");
            // Bobcat Trailer Company, Inc. (1 codes)
            WMI_MAP.put("4PG", "Bobcat Trailer Company, Inc.");
            // Boca EV (1 codes)
            WMI_MAP.put("7Y6", "Boca EV");
            // Bocats (1 codes)
            WMI_MAP.put("15R", "Bocats");
            // Bocebike (1 codes)
            WMI_MAP.put("SF6", "Bocebike");
            // Bockmann Fahrzeugwerke Gmbh (1 codes)
            WMI_MAP.put("WB0", "Bockmann Fahrzeugwerke Gmbh");
            // Bogdan (1 codes)
            WMI_MAP.put("XU3", "Bogdan");
            // Bollinger Motors, Inc. (1 codes)
            WMI_MAP.put("7WE", "Bollinger Motors, Inc.");
            // Bonanza Trailers (1 codes)
            WMI_MAP.put("1X7", "Bonanza Trailers");
            // Boom (2 codes)
            WMI_MAP.put("7XK", "Boom");
            WMI_MAP.put("L2B", "Boom");
            // Borgward (1 codes)
            WMI_MAP.put("WYH", "Borgward");
            // Bosheng (1 codes)
            WMI_MAP.put("H2E", "Bosheng");
            // Boss Equipment Trailer (1 codes)
            WMI_MAP.put("16D", "Boss Equipment Trailer");
            // Boss Motor (1 codes)
            WMI_MAP.put("7T1", "Boss Motor");
            // Boundless Recreation (1 codes)
            WMI_MAP.put("730", "Boundless Recreation");
            // Bourg Chemical Distributing, INC (1 codes)
            WMI_MAP.put("4J1", "Bourg Chemical Distributing, INC");
            // Boxabl Inc. (1 codes)
            WMI_MAP.put("7WC", "Boxabl Inc.");
            // Braaap Motorcycles (1 codes)
            WMI_MAP.put("6MD", "Braaap Motorcycles");
            // Brammo (1 codes)
            WMI_MAP.put("51R", "Brammo");
            // Brandt (1 codes)
            WMI_MAP.put("2BY", "Brandt");
            // Brave (1 codes)
            WMI_MAP.put("58G", "Brave");
            // Bravo Trailers (1 codes)
            WMI_MAP.put("542", "Bravo Trailers");
            // Braxton Creek (1 codes)
            WMI_MAP.put("7HF", "Braxton Creek");
            // Breeze (1 codes)
            WMI_MAP.put("72G", "Breeze");
            // Breezy (1 codes)
            WMI_MAP.put("7YE", "Breezy");
            // Bremach (1 codes)
            WMI_MAP.put("7P2", "Bremach");
            // Brenderup Trailers (1 codes)
            WMI_MAP.put("UH2", "Brenderup Trailers");
            // Brewer Cote Southwest (1 codes)
            WMI_MAP.put("BCA", "Brewer Cote Southwest");
            // Briab (1 codes)
            WMI_MAP.put("YT1", "Briab");
            // Brian James Trailers (1 codes)
            WMI_MAP.put("SJB", "Brian James Trailers");
            // Bridgewater Steel LLC (1 codes)
            WMI_MAP.put("7K1", "Bridgewater Steel LLC");
            // Brightdrop (1 codes)
            WMI_MAP.put("5G5", "Brightdrop");
            // Brilliance (3 codes)
            WMI_MAP.put("LYN", "Brilliance");
            WMI_MAP.put("LYS", "Brilliance");
            WMI_MAP.put("LYU", "Brilliance");
            // Brp (2 codes)
            WMI_MAP.put("RFG", "Brp");
            WMI_MAP.put("RLV", "Brp");
            // Bruder (1 codes)
            WMI_MAP.put("6SB", "Bruder");
            // Bruno Independent Living Aids (1 codes)
            WMI_MAP.put("54L", "Bruno Independent Living Aids");
            // Btl (2 codes)
            WMI_MAP.put("1CY", "Btl");
            WMI_MAP.put("7ZG", "Btl");
            // Buck Dandy (1 codes)
            WMI_MAP.put("4DH", "Buck Dandy");
            // Buckbilt Trailers, Inc. (1 codes)
            WMI_MAP.put("5M0", "Buckbilt Trailers, Inc.");
            // Buckshot Trailers (1 codes)
            WMI_MAP.put("3GR", "Buckshot Trailers");
            // Buell (ebr) (4 codes)
            WMI_MAP.put("4MZ", "Buell (ebr)");
            WMI_MAP.put("546", "Buell (ebr)");
            WMI_MAP.put("5MZ", "Buell (ebr)");
            WMI_MAP.put("95Z", "Buell (ebr)");
            // Bug Motors (1 codes)
            WMI_MAP.put("5AC", "Bug Motors");
            // Bugatti (3 codes)
            WMI_MAP.put("VF9", "Bugatti");
            WMI_MAP.put("VFJ", "Bugatti");
            WMI_MAP.put("ZA9", "Bugatti");
            // Buick (8 codes)
            WMI_MAP.put("1G4", "Buick");
            WMI_MAP.put("2G4", "Buick");
            WMI_MAP.put("3G4", "Buick");
            WMI_MAP.put("3G5", "Buick");
            WMI_MAP.put("4GL", "Buick");
            WMI_MAP.put("5GA", "Buick");
            WMI_MAP.put("KL4", "Buick");
            WMI_MAP.put("W04", "Buick");
            // Built Trailers (1 codes)
            WMI_MAP.put("7XJ", "Built Trailers");
            // Built-Rite Trailers, INC (1 codes)
            WMI_MAP.put("48M", "Built-Rite Trailers, INC");
            // Bulldog Trailers Inc. (2 codes)
            WMI_MAP.put("5PG", "Bulldog Trailers Inc.");
            WMI_MAP.put("7N4", "Bulldog Trailers Inc.");
            // Burchda (1 codes)
            WMI_MAP.put("R2X", "Burchda");
            // Burkett's Autorama (1 codes)
            WMI_MAP.put("40B", "Burkett's Autorama");
            // Bushtee Manufacturing & Sales Inc. (1 codes)
            WMI_MAP.put("49K", "Bushtee Manufacturing & Sales Inc.");
            // Busscar (1 codes)
            WMI_MAP.put("94M", "Busscar");
            // Bwise Manufacturing (1 codes)
            WMI_MAP.put("58C", "Bwise Manufacturing");
            // Bws Trailer (1 codes)
            WMI_MAP.put("2XB", "Bws Trailer");
            // Bye-Rite Trailer Sales (2 codes)
            WMI_MAP.put("5VT", "Bye-Rite Trailer Sales");
            WMI_MAP.put("7F3", "Bye-Rite Trailer Sales");
            // C & A Trailers LLC (1 codes)
            WMI_MAP.put("7T3", "C & A Trailers LLC");
            // C & C Trailer & Body Co., Inc. (1 codes)
            WMI_MAP.put("4KX", "C & C Trailer & Body Co., Inc.");
            // C & C Trailer Manufacturing (1 codes)
            WMI_MAP.put("51S", "C & C Trailer Manufacturing");
            // C & H Quality Trailer Sales (1 codes)
            WMI_MAP.put("5GP", "C & H Quality Trailer Sales");
            // C & S Trailer World (1 codes)
            WMI_MAP.put("44Z", "C & S Trailer World");
            // C And R (1 codes)
            WMI_MAP.put("7XY", "C And R");
            // C M Mart, INC (phantom Trailers) (1 codes)
            WMI_MAP.put("4P6", "C M Mart, INC (phantom Trailers)");
            // C Trailers LLC (1 codes)
            WMI_MAP.put("71P", "C Trailers LLC");
            // C&b Manufacturing (hitchdoc) (1 codes)
            WMI_MAP.put("572", "C&b Manufacturing (hitchdoc)");
            // C&b Quality Trailer Works (1 codes)
            WMI_MAP.put("4JU", "C&b Quality Trailer Works");
            // C&m Trailers INC (1 codes)
            WMI_MAP.put("5VN", "C&m Trailers INC");
            // C.d. Spectrum Inc. (1 codes)
            WMI_MAP.put("41C", "C.d. Spectrum Inc.");
            // C.e. Smith Company (1 codes)
            WMI_MAP.put("4KF", "C.e. Smith Company");
            // C.f.'s Welding Service & Custom Built Trailers (1 codes)
            WMI_MAP.put("5SR", "C.f.'s Welding Service & Custom Built Trailers");
            // C.gallegos (1 codes)
            WMI_MAP.put("3DG", "C.gallegos");
            // C.v. INC (1 codes)
            WMI_MAP.put("4HC", "C.v. INC");
            // Cadillac (12 codes)
            WMI_MAP.put("1G6", "Cadillac");
            WMI_MAP.put("1GE", "Cadillac");
            WMI_MAP.put("1GY", "Cadillac");
            WMI_MAP.put("2G6", "Cadillac");
            WMI_MAP.put("2GE", "Cadillac");
            WMI_MAP.put("3G6", "Cadillac");
            WMI_MAP.put("3GG", "Cadillac");
            WMI_MAP.put("3GY", "Cadillac");
            WMI_MAP.put("KL6", "Cadillac");
            WMI_MAP.put("LRB", "Cadillac");
            WMI_MAP.put("LRE", "Cadillac");
            WMI_MAP.put("W06", "Cadillac");
            // Cagiva (2 codes)
            WMI_MAP.put("ZCG", "Cagiva");
            WMI_MAP.put("ZDX", "Cagiva");
            // Cajun Gear INC (1 codes)
            WMI_MAP.put("410", "Cajun Gear INC");
            // Cake (1 codes)
            WMI_MAP.put("YW2", "Cake");
            // Calico Trailer (1 codes)
            WMI_MAP.put("4GA", "Calico Trailer");
            // California Scooter (1 codes)
            WMI_MAP.put("52G", "California Scooter");
            // Cam Superline (3 codes)
            WMI_MAP.put("5JP", "Cam Superline");
            WMI_MAP.put("5JW", "Cam Superline");
            WMI_MAP.put("5ZC", "Cam Superline");
            // Camelot (1 codes)
            WMI_MAP.put("102", "Camelot");
            // Camp (1 codes)
            WMI_MAP.put("40K", "Camp");
            // Camp-Let (1 codes)
            WMI_MAP.put("UHL", "Camp-Let");
            // Campinawe (1 codes)
            WMI_MAP.put("733", "Campinawe");
            // Can-Am (7 codes)
            WMI_MAP.put("2BV", "Can-Am");
            WMI_MAP.put("2BW", "Can-Am");
            WMI_MAP.put("2BX", "Can-Am");
            WMI_MAP.put("2BZ", "Can-Am");
            WMI_MAP.put("3JB", "Can-Am");
            WMI_MAP.put("3JC", "Can-Am");
            WMI_MAP.put("RX8", "Can-Am");
            // Cannondale Corporation (1 codes)
            WMI_MAP.put("5B6", "Cannondale Corporation");
            // Canoo (2 codes)
            WMI_MAP.put("7TN", "Canoo");
            WMI_MAP.put("7WT", "Canoo");
            // Caofen (1 codes)
            WMI_MAP.put("LDU", "Caofen");
            // Capacity Trucks (1 codes)
            WMI_MAP.put("4LM", "Capacity Trucks");
            // Capstone (1 codes)
            WMI_MAP.put("7JF", "Capstone");
            // Car Mate Trailers (1 codes)
            WMI_MAP.put("5A3", "Car Mate Trailers");
            // Car*mate Trailers (1 codes)
            WMI_MAP.put("4PK", "Car*mate Trailers");
            // Cargo America (1 codes)
            WMI_MAP.put("5LL", "Cargo America");
            // Cargo Craft ,inc. (1 codes)
            WMI_MAP.put("4D6", "Cargo Craft ,inc.");
            // Cargo Plus (1 codes)
            WMI_MAP.put("467", "Cargo Plus");
            // Cargo South (1 codes)
            WMI_MAP.put("5LB", "Cargo South");
            // Cargo United, LLC (1 codes)
            WMI_MAP.put("7ZY", "Cargo United, LLC");
            // Carmex (1 codes)
            WMI_MAP.put("3PT", "Carmex");
            // Carnai Trailers Inc. (1 codes)
            WMI_MAP.put("5FM", "Carnai Trailers Inc.");
            // Carolina Running Gear (1 codes)
            WMI_MAP.put("11L", "Carolina Running Gear");
            // Carriage (3 codes)
            WMI_MAP.put("13T", "Carriage");
            WMI_MAP.put("16F", "Carriage");
            WMI_MAP.put("16S", "Carriage");
            // Carrocerias Ayats (1 codes)
            WMI_MAP.put("VS9", "Carrocerias Ayats");
            // Carrocerias De Lucio (1 codes)
            WMI_MAP.put("3BY", "Carrocerias De Lucio");
            // Carrus (1 codes)
            WMI_MAP.put("YS9", "Carrus");
            // Carson Trailer (1 codes)
            WMI_MAP.put("4HX", "Carson Trailer");
            // Cart-Away Concrete (1 codes)
            WMI_MAP.put("4MF", "Cart-Away Concrete");
            // Carter Brothers Mfg. Co. INC (1 codes)
            WMI_MAP.put("4EG", "Carter Brothers Mfg. Co. INC");
            // Carver (1 codes)
            WMI_MAP.put("UHN", "Carver");
            // Catalina Marina (1 codes)
            WMI_MAP.put("18F", "Catalina Marina");
            // Caterham (2 codes)
            WMI_MAP.put("SAZ", "Caterham");
            WMI_MAP.put("SXC", "Caterham");
            // Caterpillar (1 codes)
            WMI_MAP.put("4UF", "Caterpillar");
            // Ccg Corporation (1 codes)
            WMI_MAP.put("43A", "Ccg Corporation");
            // Celltech (1 codes)
            WMI_MAP.put("7UT", "Celltech");
            // Celltech Trailers (2 codes)
            WMI_MAP.put("7XL", "Celltech Trailers");
            WMI_MAP.put("7XX", "Celltech Trailers");
            // Cenntro (3 codes)
            WMI_MAP.put("7H8", "Cenntro");
            WMI_MAP.put("7MW", "Cenntro");
            WMI_MAP.put("7ZD", "Cenntro");
            // Centex (1 codes)
            WMI_MAP.put("5RH", "Centex");
            // Central Trailer Corp (1 codes)
            WMI_MAP.put("5CN", "Central Trailer Corp");
            // Centreville Tag-A-Long Trailers (1 codes)
            WMI_MAP.put("5JV", "Centreville Tag-A-Long Trailers");
            // Centurion (1 codes)
            WMI_MAP.put("5D6", "Centurion");
            // Chairiot Mobility (1 codes)
            WMI_MAP.put("57L", "Chairiot Mobility");
            // Challenger Trailer (1 codes)
            WMI_MAP.put("AAW", "Challenger Trailer");
            // Champion Telecom (1 codes)
            WMI_MAP.put("57D", "Champion Telecom");
            // Changan (22 codes)
            WMI_MAP.put("LWB", "Changan");
            WMI_MAP.put("LWC", "Changan");
            WMI_MAP.put("LWD", "Changan");
            WMI_MAP.put("LWE", "Changan");
            WMI_MAP.put("LWF", "Changan");
            WMI_MAP.put("LWG", "Changan");
            WMI_MAP.put("LWH", "Changan");
            WMI_MAP.put("LWJ", "Changan");
            WMI_MAP.put("LWK", "Changan");
            WMI_MAP.put("LWL", "Changan");
            WMI_MAP.put("LWM", "Changan");
            WMI_MAP.put("LWN", "Changan");
            WMI_MAP.put("LWP", "Changan");
            WMI_MAP.put("LWR", "Changan");
            WMI_MAP.put("LWS", "Changan");
            WMI_MAP.put("LWT", "Changan");
            WMI_MAP.put("LWU", "Changan");
            WMI_MAP.put("LWW", "Changan");
            WMI_MAP.put("LWX", "Changan");
            WMI_MAP.put("LWY", "Changan");
            WMI_MAP.put("LWZ", "Changan");
            WMI_MAP.put("LZZ", "Changan");
            // Changan PSA (1 codes)
            WMI_MAP.put("LPA", "Changan PSA");
            // Changan Suzuki (1 codes)
            WMI_MAP.put("LS5", "Changan Suzuki");
            // Chaparral (1 codes)
            WMI_MAP.put("746", "Chaparral");
            // Charleston Marine Containers (1 codes)
            WMI_MAP.put("5D7", "Charleston Marine Containers");
            // Charmac (1 codes)
            WMI_MAP.put("710", "Charmac");
            // Charmac Trailers (1 codes)
            WMI_MAP.put("4RY", "Charmac Trailers");
            // Chase Trailers, LLC (1 codes)
            WMI_MAP.put("5YE", "Chase Trailers, LLC");
            // Checker (1 codes)
            WMI_MAP.put("1CM", "Checker");
            // Cheerdmoto (1 codes)
            WMI_MAP.put("R46", "Cheerdmoto");
            // Cheeta (1 codes)
            WMI_MAP.put("LT4", "Cheeta");
            // Cheetah Chassis (1 codes)
            WMI_MAP.put("5EF", "Cheetah Chassis");
            // Chery (30 codes)
            WMI_MAP.put("98R", "Chery");
            WMI_MAP.put("LCA", "Chery");
            WMI_MAP.put("LCB", "Chery");
            WMI_MAP.put("LCC", "Chery");
            WMI_MAP.put("LCD", "Chery");
            WMI_MAP.put("LCE", "Chery");
            WMI_MAP.put("LP1", "Chery");
            WMI_MAP.put("LP8", "Chery");
            WMI_MAP.put("LPB", "Chery");
            WMI_MAP.put("LPC", "Chery");
            WMI_MAP.put("LPD", "Chery");
            WMI_MAP.put("LPF", "Chery");
            WMI_MAP.put("LPG", "Chery");
            WMI_MAP.put("LPH", "Chery");
            WMI_MAP.put("LPJ", "Chery");
            WMI_MAP.put("LPK", "Chery");
            WMI_MAP.put("LPL", "Chery");
            WMI_MAP.put("LPM", "Chery");
            WMI_MAP.put("LPN", "Chery");
            WMI_MAP.put("LPP", "Chery");
            WMI_MAP.put("LPR", "Chery");
            WMI_MAP.put("LPT", "Chery");
            WMI_MAP.put("LPU", "Chery");
            WMI_MAP.put("LPV", "Chery");
            WMI_MAP.put("LPW", "Chery");
            WMI_MAP.put("LPX", "Chery");
            WMI_MAP.put("LPY", "Chery");
            WMI_MAP.put("LPZ", "Chery");
            WMI_MAP.put("LVV", "Chery");
            WMI_MAP.put("XXV", "Chery");
            // Chessline, Inc. (1 codes)
            WMI_MAP.put("40N", "Chessline, Inc.");
            // Cheval Liberte (1 codes)
            WMI_MAP.put("VKD", "Cheval Liberte");
            // Chevrolet (44 codes)
            WMI_MAP.put("1G1", "Chevrolet");
            WMI_MAP.put("1GA", "Chevrolet");
            WMI_MAP.put("1GB", "Chevrolet");
            WMI_MAP.put("1GC", "Chevrolet");
            WMI_MAP.put("1GD", "Chevrolet");
            WMI_MAP.put("1GG", "Chevrolet");
            WMI_MAP.put("1GN", "Chevrolet");
            WMI_MAP.put("1HA", "Chevrolet");
            WMI_MAP.put("1HT", "Chevrolet");
            WMI_MAP.put("2C1", "Chevrolet");
            WMI_MAP.put("2CC", "Chevrolet");
            WMI_MAP.put("2G1", "Chevrolet");
            WMI_MAP.put("2G8", "Chevrolet");
            WMI_MAP.put("2GA", "Chevrolet");
            WMI_MAP.put("2GB", "Chevrolet");
            WMI_MAP.put("2GC", "Chevrolet");
            WMI_MAP.put("2GN", "Chevrolet");
            WMI_MAP.put("3G1", "Chevrolet");
            WMI_MAP.put("3G8", "Chevrolet");
            WMI_MAP.put("3GB", "Chevrolet");
            WMI_MAP.put("3GC", "Chevrolet");
            WMI_MAP.put("3GE", "Chevrolet");
            WMI_MAP.put("3GN", "Chevrolet");
            WMI_MAP.put("4G1", "Chevrolet");
            WMI_MAP.put("4G3", "Chevrolet");
            WMI_MAP.put("4KB", "Chevrolet");
            WMI_MAP.put("4VZ", "Chevrolet");
            WMI_MAP.put("4W1", "Chevrolet");
            WMI_MAP.put("54D", "Chevrolet");
            WMI_MAP.put("5WE", "Chevrolet");
            WMI_MAP.put("6G3", "Chevrolet");
            WMI_MAP.put("722", "Chevrolet");
            WMI_MAP.put("9BG", "Chevrolet");
            WMI_MAP.put("J81", "Chevrolet");
            WMI_MAP.put("J8B", "Chevrolet");
            WMI_MAP.put("J8Z", "Chevrolet");
            WMI_MAP.put("KL1", "Chevrolet");
            WMI_MAP.put("KL5", "Chevrolet");
            WMI_MAP.put("KL7", "Chevrolet");
            WMI_MAP.put("KL8", "Chevrolet");
            WMI_MAP.put("LZG", "Chevrolet");
            WMI_MAP.put("LZP", "Chevrolet");
            WMI_MAP.put("XF9", "Chevrolet");
            WMI_MAP.put("XTU", "Chevrolet");
            // Chicago Scooter Company (1 codes)
            WMI_MAP.put("LEH", "Chicago Scooter Company");
            // Chilton Manufacturing Corp. (1 codes)
            WMI_MAP.put("14D", "Chilton Manufacturing Corp.");
            // Chilton Trailers (1 codes)
            WMI_MAP.put("7SN", "Chilton Trailers");
            // China Off-Road Products, Inc. (1 codes)
            WMI_MAP.put("5XK", "China Off-Road Products, Inc.");
            // Chinook (1 codes)
            WMI_MAP.put("7KX", "Chinook");
            // Chite (1 codes)
            WMI_MAP.put("HL5", "Chite");
            // Chongqing Kaier Motorcycle (1 codes)
            WMI_MAP.put("LYE", "Chongqing Kaier Motorcycle");
            // Chongqing Rato (1 codes)
            WMI_MAP.put("LRP", "Chongqing Rato");
            // Chongquing Dajiang Motorcycles (1 codes)
            WMI_MAP.put("L1P", "Chongquing Dajiang Motorcycles");
            // Chrysler (41 codes)
            WMI_MAP.put("1A4", "Chrysler");
            WMI_MAP.put("1A8", "Chrysler");
            WMI_MAP.put("1B4", "Chrysler");
            WMI_MAP.put("1C3", "Chrysler");
            WMI_MAP.put("1C4", "Chrysler");
            WMI_MAP.put("1C6", "Chrysler");
            WMI_MAP.put("1C8", "Chrysler");
            WMI_MAP.put("2A2", "Chrysler");
            WMI_MAP.put("2A3", "Chrysler");
            WMI_MAP.put("2A4", "Chrysler");
            WMI_MAP.put("2A5", "Chrysler");
            WMI_MAP.put("2A6", "Chrysler");
            WMI_MAP.put("2A7", "Chrysler");
            WMI_MAP.put("2A8", "Chrysler");
            WMI_MAP.put("2C3", "Chrysler");
            WMI_MAP.put("2C4", "Chrysler");
            WMI_MAP.put("2C5", "Chrysler");
            WMI_MAP.put("2C6", "Chrysler");
            WMI_MAP.put("2C7", "Chrysler");
            WMI_MAP.put("2C8", "Chrysler");
            WMI_MAP.put("2CA", "Chrysler");
            WMI_MAP.put("2CK", "Chrysler");
            WMI_MAP.put("2CM", "Chrysler");
            WMI_MAP.put("2CN", "Chrysler");
            WMI_MAP.put("2CP", "Chrysler");
            WMI_MAP.put("2CZ", "Chrysler");
            WMI_MAP.put("3A2", "Chrysler");
            WMI_MAP.put("3A3", "Chrysler");
            WMI_MAP.put("3A4", "Chrysler");
            WMI_MAP.put("3A6", "Chrysler");
            WMI_MAP.put("3A7", "Chrysler");
            WMI_MAP.put("3A8", "Chrysler");
            WMI_MAP.put("3C4", "Chrysler");
            WMI_MAP.put("3C6", "Chrysler");
            WMI_MAP.put("3C8", "Chrysler");
            WMI_MAP.put("3CA", "Chrysler");
            WMI_MAP.put("4C3", "Chrysler");
            WMI_MAP.put("LCU", "Chrysler");
            WMI_MAP.put("LCV", "Chrysler");
            WMI_MAP.put("LCX", "Chrysler");
            WMI_MAP.put("ZC2", "Chrysler");
            // Chuy's C&5 Trailers (1 codes)
            WMI_MAP.put("7N3", "Chuy's C&5 Trailers");
            // Cimarron Trailers, Inc. (1 codes)
            WMI_MAP.put("5PA", "Cimarron Trailers, Inc.");
            // Cimc (1 codes)
            WMI_MAP.put("57V", "Cimc");
            // Cimc Reefer Trailer,inc (1 codes)
            WMI_MAP.put("527", "Cimc Reefer Trailer,inc");
            // Circle H Trailer Company (1 codes)
            WMI_MAP.put("493", "Circle H Trailer Company");
            // Circle J (1 codes)
            WMI_MAP.put("1WZ", "Circle J");
            // Circle J Trailers (1 codes)
            WMI_MAP.put("51P", "Circle J Trailers");
            // Citroen (1 codes)
            WMI_MAP.put("935", "Citroen");
            // Citroën (11 codes)
            WMI_MAP.put("VF7", "Citroën");
            WMI_MAP.put("VFB", "Citroën");
            WMI_MAP.put("VFC", "Citroën");
            WMI_MAP.put("VFY", "Citroën");
            WMI_MAP.put("VFZ", "Citroën");
            WMI_MAP.put("VGE", "Citroën");
            WMI_MAP.put("VLE", "Citroën");
            WMI_MAP.put("VLH", "Citroën");
            WMI_MAP.put("VSC", "Citroën");
            WMI_MAP.put("VTE", "Citroën");
            WMI_MAP.put("X89", "Citroën");
            // City Trailers (1 codes)
            WMI_MAP.put("11N", "City Trailers");
            // City-El (1 codes)
            WMI_MAP.put("UH5", "City-El");
            // Cjay Trailers Inc. (1 codes)
            WMI_MAP.put("2JA", "Cjay Trailers Inc.");
            // Clark Trailer Service (1 codes)
            WMI_MAP.put("1CD", "Clark Trailer Service");
            // Classic Legends (1 codes)
            WMI_MAP.put("MZD", "Classic Legends");
            // Classic Motorcycles & Sidecars (1 codes)
            WMI_MAP.put("5F0", "Classic Motorcycles & Sidecars");
            // Classic Roadsters (1 codes)
            WMI_MAP.put("4CR", "Classic Roadsters");
            // Classic Trailers, INC (1 codes)
            WMI_MAP.put("4K6", "Classic Trailers, INC");
            // Classic Welding (1 codes)
            WMI_MAP.put("4C4", "Classic Welding");
            // Clay's Trailer Sales (1 codes)
            WMI_MAP.put("55J", "Clay's Trailer Sales");
            // Clement Industries (1 codes)
            WMI_MAP.put("5C2", "Clement Industries");
            // Clenet Coachworks (1 codes)
            WMI_MAP.put("16C", "Clenet Coachworks");
            // Cleveland Cyclewerks (1 codes)
            WMI_MAP.put("58F", "Cleveland Cyclewerks");
            // Club Car (2 codes)
            WMI_MAP.put("52M", "Club Car");
            WMI_MAP.put("5J5", "Club Car");
            // Cm (1 codes)
            WMI_MAP.put("49T", "Cm");
            // Cmi (1 codes)
            WMI_MAP.put("4MJ", "Cmi");
            // Coachmen (1 codes)
            WMI_MAP.put("1TC", "Coachmen");
            // Coal Mountain (1 codes)
            WMI_MAP.put("7LH", "Coal Mountain");
            // Coal Region Trailers (1 codes)
            WMI_MAP.put("7T7", "Coal Region Trailers");
            // Coala (1 codes)
            WMI_MAP.put("7ZW", "Coala");
            // Coast 2 Coast (1 codes)
            WMI_MAP.put("7V1", "Coast 2 Coast");
            // Coastline Trailer Mfg (1 codes)
            WMI_MAP.put("555", "Coastline Trailer Mfg");
            // Cobra Industries (1 codes)
            WMI_MAP.put("1CA", "Cobra Industries");
            // Coda (1 codes)
            WMI_MAP.put("53G", "Coda");
            // Coleman (1 codes)
            WMI_MAP.put("4CS", "Coleman");
            // Colorado (1 codes)
            WMI_MAP.put("4CC", "Colorado");
            // Commercial Manufacturing & Industrial, Co. (1 codes)
            WMI_MAP.put("5GY", "Commercial Manufacturing & Industrial, Co.");
            // Commercial Vehicles Cv (1 codes)
            WMI_MAP.put("4B2", "Commercial Vehicles Cv");
            // Commodore Trailers (1 codes)
            WMI_MAP.put("59L", "Commodore Trailers");
            // Compaks (2 codes)
            WMI_MAP.put("7PH", "Compaks");
            WMI_MAP.put("R1V", "Compaks");
            // Compass (1 codes)
            WMI_MAP.put("7ZP", "Compass");
    }

    private static void initWMI2() {
            // Computer Designed Chassis Inc. (1 codes)
            WMI_MAP.put("48L", "Computer Designed Chassis Inc.");
            // Con-Way Manufacturing (1 codes)
            WMI_MAP.put("1RZ", "Con-Way Manufacturing");
            // Consulier Gtp (1 codes)
            WMI_MAP.put("43C", "Consulier Gtp");
            // Contemporary Classic Cars (ccc) (1 codes)
            WMI_MAP.put("58M", "Contemporary Classic Cars (ccc)");
            // Continental Mixer (1 codes)
            WMI_MAP.put("1HC", "Continental Mixer");
            // Continental Trailers (1 codes)
            WMI_MAP.put("1ZJ", "Continental Trailers");
            // Corpus Trailers (1 codes)
            WMI_MAP.put("3F5", "Corpus Trailers");
            // Correct Craft INC (1 codes)
            WMI_MAP.put("1CK", "Correct Craft INC");
            // Costin Sports Car (1 codes)
            WMI_MAP.put("TMC", "Costin Sports Car");
            // Cottrell (1 codes)
            WMI_MAP.put("5E0", "Cottrell");
            // Country Coach (1 codes)
            WMI_MAP.put("4U7", "Country Coach");
            // Covered Wagon Trailers (1 codes)
            WMI_MAP.put("53F", "Covered Wagon Trailers");
            // Coyote Mfg Co. (1 codes)
            WMI_MAP.put("500", "Coyote Mfg Co.");
            // Cpi (1 codes)
            WMI_MAP.put("RFT", "Cpi");
            // Cps Trailer Company (1 codes)
            WMI_MAP.put("4Z4", "Cps Trailer Company");
            // Crafton Equipment (1 codes)
            WMI_MAP.put("5GG", "Crafton Equipment");
            // Crary (1 codes)
            WMI_MAP.put("5VJ", "Crary");
            // Crater Trailers Of La, LLC (1 codes)
            WMI_MAP.put("50R", "Crater Trailers Of La, LLC");
            // Creative Trailer Concepts (1 codes)
            WMI_MAP.put("5K7", "Creative Trailer Concepts");
            // Criterion (1 codes)
            WMI_MAP.put("7HV", "Criterion");
            // Cronkhite Industries (1 codes)
            WMI_MAP.put("473", "Cronkhite Industries");
            // Cross Country (1 codes)
            WMI_MAP.put("431", "Cross Country");
            // Cross Trailers (1 codes)
            WMI_MAP.put("58E", "Cross Trailers");
            // Crossroads (1 codes)
            WMI_MAP.put("4V0", "Crossroads");
            // Crossroads Industries (1 codes)
            WMI_MAP.put("47T", "Crossroads Industries");
            // Cruise (1 codes)
            WMI_MAP.put("5G2", "Cruise");
            // Cruise Air (1 codes)
            WMI_MAP.put("5BC", "Cruise Air");
            // Currahee Trailers (1 codes)
            WMI_MAP.put("7UL", "Currahee Trailers");
            // Cushman (2 codes)
            WMI_MAP.put("10R", "Cushman");
            WMI_MAP.put("1CU", "Cushman");
            // Custom Haul (1 codes)
            WMI_MAP.put("176", "Custom Haul");
            // Custom Hauler (1 codes)
            WMI_MAP.put("40Z", "Custom Hauler");
            // Custom Pull Trailer (1 codes)
            WMI_MAP.put("5DS", "Custom Pull Trailer");
            // Custom Trailers Of Texas (1 codes)
            WMI_MAP.put("4G0", "Custom Trailers Of Texas");
            // Customized Utility Trailers (1 codes)
            WMI_MAP.put("5HF", "Customized Utility Trailers");
            // Cw Welding And Fabrication, LLC (1 codes)
            WMI_MAP.put("5RF", "Cw Welding And Fabrication, LLC");
            // Cynergy Cargo (1 codes)
            WMI_MAP.put("55Y", "Cynergy Cargo");
            // Cynergy Cargo2 LLC (1 codes)
            WMI_MAP.put("7NH", "Cynergy Cargo2 LLC");
            // Cz Engineering, Inc. (1 codes)
            WMI_MAP.put("4CZ", "Cz Engineering, Inc.");
            // D & P Welding (1 codes)
            WMI_MAP.put("13K", "D & P Welding");
            // D Hart Designs INC (1 codes)
            WMI_MAP.put("5HH", "D Hart Designs INC");
            // Dach (2 codes)
            WMI_MAP.put("73G", "Dach");
            WMI_MAP.put("7ZT", "Dach");
            // Dachi Golf Cart (1 codes)
            WMI_MAP.put("LP4", "Dachi Golf Cart");
            // Dacia (2 codes)
            WMI_MAP.put("LZS", "Dacia");
            WMI_MAP.put("VFE", "Dacia");
            // Dacus Manufacturing Inc. (1 codes)
            WMI_MAP.put("41U", "Dacus Manufacturing Inc.");
            // Daelim (2 codes)
            WMI_MAP.put("VTY", "Daelim");
            WMI_MAP.put("VTZ", "Daelim");
            // Daewoo (15 codes)
            WMI_MAP.put("5GD", "Daewoo");
            WMI_MAP.put("KLA", "Daewoo");
            WMI_MAP.put("KLC", "Daewoo");
            WMI_MAP.put("KLE", "Daewoo");
            WMI_MAP.put("KLF", "Daewoo");
            WMI_MAP.put("KLG", "Daewoo");
            WMI_MAP.put("KLH", "Daewoo");
            WMI_MAP.put("KLJ", "Daewoo");
            WMI_MAP.put("KLL", "Daewoo");
            WMI_MAP.put("KLM", "Daewoo");
            WMI_MAP.put("KLN", "Daewoo");
            WMI_MAP.put("KLT", "Daewoo");
            WMI_MAP.put("KLU", "Daewoo");
            WMI_MAP.put("KLY", "Daewoo");
            WMI_MAP.put("VTD", "Daewoo");
            // Dafu (1 codes)
            WMI_MAP.put("L5D", "Dafu");
            // Daihatsu (7 codes)
            WMI_MAP.put("JD1", "Daihatsu");
            WMI_MAP.put("JD2", "Daihatsu");
            WMI_MAP.put("JD3", "Daihatsu");
            WMI_MAP.put("JD4", "Daihatsu");
            WMI_MAP.put("JDA", "Daihatsu");
            WMI_MAP.put("JDB", "Daihatsu");
            WMI_MAP.put("JDC", "Daihatsu");
            // Daimler (1 codes)
            WMI_MAP.put("SAC", "Daimler");
            // Daix (1 codes)
            WMI_MAP.put("L37", "Daix");
            // Dakota Manufacturing Co. / Trail-Eze (1 codes)
            WMI_MAP.put("1DA", "Dakota Manufacturing Co. / Trail-Eze");
            // Dameron (1 codes)
            WMI_MAP.put("1ZG", "Dameron");
            // Danzer Industries, INC (1 codes)
            WMI_MAP.put("5KW", "Danzer Industries, INC");
            // Darkhorse (2 codes)
            WMI_MAP.put("721", "Darkhorse");
            WMI_MAP.put("7LZ", "Darkhorse");
            // Darpah LLC (1 codes)
            WMI_MAP.put("7M6", "Darpah LLC");
            // Dash EV (1 codes)
            WMI_MAP.put("50T", "Dash EV");
            // David Brewer Implement Inc. (1 codes)
            WMI_MAP.put("4ED", "David Brewer Implement Inc.");
            // Davidson Trailers, LLC (1 codes)
            WMI_MAP.put("7M3", "Davidson Trailers, LLC");
            // Davinci (1 codes)
            WMI_MAP.put("H7L", "Davinci");
            // Dayang (1 codes)
            WMI_MAP.put("LAT", "Dayang");
            // Dayi Motor (1 codes)
            WMI_MAP.put("R7N", "Dayi Motor");
            // Dazon ( Arizona) INC Dba Dz Motorcyle Rentals (1 codes)
            WMI_MAP.put("L4V", "Dazon ( Arizona) INC Dba Dz Motorcyle Rentals");
            // DeLorean (1 codes)
            WMI_MAP.put("SCE", "DeLorean");
            // Deceleste Sa (1 codes)
            WMI_MAP.put("9UA", "Deceleste Sa");
            // Deep South Cargo Trailers LLC (2 codes)
            WMI_MAP.put("7FD", "Deep South Cargo Trailers LLC");
            WMI_MAP.put("7JK", "Deep South Cargo Trailers LLC");
            // Delco Trailers (1 codes)
            WMI_MAP.put("5WW", "Delco Trailers");
            // Dell Rapids Custom Trailers (1 codes)
            WMI_MAP.put("576", "Dell Rapids Custom Trailers");
            // Della Terra Trailer (1 codes)
            WMI_MAP.put("7JJ", "Della Terra Trailer");
            // Delta Manufacturing, Inc. (1 codes)
            WMI_MAP.put("4MW", "Delta Manufacturing, Inc.");
            // Delucio USA (1 codes)
            WMI_MAP.put("7LV", "Delucio USA");
            // Denago EV (1 codes)
            WMI_MAP.put("7XB", "Denago EV");
            // Dennis (1 codes)
            WMI_MAP.put("SEG", "Dennis");
            // Denzel (2 codes)
            WMI_MAP.put("R2F", "Denzel");
            WMI_MAP.put("R3J", "Denzel");
            // Department Store (1 codes)
            WMI_MAP.put("R3G", "Department Store");
            // Derbi (1 codes)
            WMI_MAP.put("VTR", "Derbi");
            // Designline International Holdings (1 codes)
            WMI_MAP.put("7DL", "Designline International Holdings");
            // Destiny (1 codes)
            WMI_MAP.put("4CE", "Destiny");
            // Determan Welding & Tank Service, Inc. (1 codes)
            WMI_MAP.put("1LU", "Determan Welding & Tank Service, Inc.");
            // Dhm Trailers (1 codes)
            WMI_MAP.put("5ZL", "Dhm Trailers");
            // Dhs Systems (1 codes)
            WMI_MAP.put("52B", "Dhs Systems");
            // Di-Mond Trailers, Inc. (1 codes)
            WMI_MAP.put("2DM", "Di-Mond Trailers, Inc.");
            // Diablo (1 codes)
            WMI_MAP.put("7XD", "Diablo");
            // Diamo (1 codes)
            WMI_MAP.put("L1E", "Diamo");
            // Diamond C Farm Equipment (1 codes)
            WMI_MAP.put("5FK", "Diamond C Farm Equipment");
            // Diamond C Trailer Mfg. (1 codes)
            WMI_MAP.put("46U", "Diamond C Trailer Mfg.");
            // Diamond Cargo (2 codes)
            WMI_MAP.put("53N", "Diamond Cargo");
            WMI_MAP.put("5UZ", "Diamond Cargo");
            // Diamond City Trailer (1 codes)
            WMI_MAP.put("597", "Diamond City Trailer");
            // Diamond Hawg Mfg (1 codes)
            WMI_MAP.put("7RS", "Diamond Hawg Mfg");
            // Diamond T Trailers Mfg. Co. (1 codes)
            WMI_MAP.put("5FW", "Diamond T Trailers Mfg. Co.");
            // Diamondback Trailer Mfg. (1 codes)
            WMI_MAP.put("4NG", "Diamondback Trailer Mfg.");
            // Dimen (1 codes)
            WMI_MAP.put("R3R", "Dimen");
            // Direct Trailer (1 codes)
            WMI_MAP.put("5UJ", "Direct Trailer");
            // Discovery Cargo Trailers, Inc. (1 codes)
            WMI_MAP.put("7G1", "Discovery Cargo Trailers, Inc.");
            // Display Solutions INC (1 codes)
            WMI_MAP.put("5HJ", "Display Solutions INC");
            // Ditch Witch (1 codes)
            WMI_MAP.put("1DS", "Ditch Witch");
            // Dively Mfg. Co. (1 codes)
            WMI_MAP.put("44X", "Dively Mfg. Co.");
            // Diversified Truck & Trailer, INC (1 codes)
            WMI_MAP.put("1U0", "Diversified Truck & Trailer, INC");
            // Dixie Craft Trailers INC (1 codes)
            WMI_MAP.put("13D", "Dixie Craft Trailers INC");
            // Dm (1 codes)
            WMI_MAP.put("7R5", "Dm");
            // Dna Enterprises INC (1 codes)
            WMI_MAP.put("4DG", "Dna Enterprises INC");
            // Dodge (49 codes)
            WMI_MAP.put("1B3", "Dodge");
            WMI_MAP.put("1B5", "Dodge");
            WMI_MAP.put("1B6", "Dodge");
            WMI_MAP.put("1B7", "Dodge");
            WMI_MAP.put("1B8", "Dodge");
            WMI_MAP.put("1C7", "Dodge");
            WMI_MAP.put("1D2", "Dodge");
            WMI_MAP.put("1D3", "Dodge");
            WMI_MAP.put("1D4", "Dodge");
            WMI_MAP.put("1D5", "Dodge");
            WMI_MAP.put("1D6", "Dodge");
            WMI_MAP.put("1D7", "Dodge");
            WMI_MAP.put("1D8", "Dodge");
            WMI_MAP.put("2B1", "Dodge");
            WMI_MAP.put("2B2", "Dodge");
            WMI_MAP.put("2B3", "Dodge");
            WMI_MAP.put("2B4", "Dodge");
            WMI_MAP.put("2B5", "Dodge");
            WMI_MAP.put("2B6", "Dodge");
            WMI_MAP.put("2B7", "Dodge");
            WMI_MAP.put("2B8", "Dodge");
            WMI_MAP.put("2D2", "Dodge");
            WMI_MAP.put("2D3", "Dodge");
            WMI_MAP.put("2D4", "Dodge");
            WMI_MAP.put("2D5", "Dodge");
            WMI_MAP.put("2D6", "Dodge");
            WMI_MAP.put("2D7", "Dodge");
            WMI_MAP.put("2D8", "Dodge");
            WMI_MAP.put("3B2", "Dodge");
            WMI_MAP.put("3B3", "Dodge");
            WMI_MAP.put("3B4", "Dodge");
            WMI_MAP.put("3B5", "Dodge");
            WMI_MAP.put("3B6", "Dodge");
            WMI_MAP.put("3B7", "Dodge");
            WMI_MAP.put("3B8", "Dodge");
            WMI_MAP.put("3C3", "Dodge");
            WMI_MAP.put("3C7", "Dodge");
            WMI_MAP.put("3D2", "Dodge");
            WMI_MAP.put("3D3", "Dodge");
            WMI_MAP.put("3D4", "Dodge");
            WMI_MAP.put("3D5", "Dodge");
            WMI_MAP.put("3D6", "Dodge");
            WMI_MAP.put("3D7", "Dodge");
            WMI_MAP.put("3D8", "Dodge");
            WMI_MAP.put("JB3", "Dodge");
            WMI_MAP.put("JB4", "Dodge");
            WMI_MAP.put("JB7", "Dodge");
            WMI_MAP.put("LZV", "Dodge");
            WMI_MAP.put("ZAC", "Dodge");
            // Dofern (1 codes)
            WMI_MAP.put("R4C", "Dofern");
            // Dogebos (1 codes)
            WMI_MAP.put("R2V", "Dogebos");
            // Dolega Trailers (1 codes)
            WMI_MAP.put("7RL", "Dolega Trailers");
            // Domine Enterprises (1 codes)
            WMI_MAP.put("53W", "Domine Enterprises");
            // Dongfang (1 codes)
            WMI_MAP.put("LXD", "Dongfang");
            // Dongfeng (17 codes)
            WMI_MAP.put("LDC", "Dongfeng");
            WMI_MAP.put("LDD", "Dongfeng");
            WMI_MAP.put("LDE", "Dongfeng");
            WMI_MAP.put("LDF", "Dongfeng");
            WMI_MAP.put("LDG", "Dongfeng");
            WMI_MAP.put("LDH", "Dongfeng");
            WMI_MAP.put("LDJ", "Dongfeng");
            WMI_MAP.put("LDK", "Dongfeng");
            WMI_MAP.put("LDL", "Dongfeng");
            WMI_MAP.put("LGA", "Dongfeng");
            WMI_MAP.put("LGD", "Dongfeng");
            WMI_MAP.put("LGE", "Dongfeng");
            WMI_MAP.put("LGF", "Dongfeng");
            WMI_MAP.put("LGG", "Dongfeng");
            WMI_MAP.put("LGH", "Dongfeng");
            WMI_MAP.put("LJD", "Dongfeng");
            WMI_MAP.put("LZH", "Dongfeng");
            // Dongfeng Honda (1 codes)
            WMI_MAP.put("LHD", "Dongfeng Honda");
            // Dongguan Tailing Electric Vehicle (1 codes)
            WMI_MAP.put("LGM", "Dongguan Tailing Electric Vehicle");
            // Dongguan Yongqiang Vehicles (1 codes)
            WMI_MAP.put("LDW", "Dongguan Yongqiang Vehicles");
            // Doohan (1 codes)
            WMI_MAP.put("L1T", "Doohan");
            // Doolittle, Foxtrail (1 codes)
            WMI_MAP.put("1DG", "Doolittle, Foxtrail");
            // Doosan (1 codes)
            WMI_MAP.put("4FV", "Doosan");
            // Dorsey (1 codes)
            WMI_MAP.put("7KY", "Dorsey");
            // Double "p" Trailers (1 codes)
            WMI_MAP.put("4FZ", "Double \"p\" Trailers");
            // Double A (1 codes)
            WMI_MAP.put("71U", "Double A");
            // Double A Trailers (2 codes)
            WMI_MAP.put("2DA", "Double A Trailers");
            WMI_MAP.put("73E", "Double A Trailers");
            // Douglas Trailers INC (1 codes)
            WMI_MAP.put("7U0", "Douglas Trailers INC");
            // Down 2 Earth Cargo LLC (1 codes)
            WMI_MAP.put("5RK", "Down 2 Earth Cargo LLC");
            // Down To Earth (1 codes)
            WMI_MAP.put("5MY", "Down To Earth");
            // Downeaster (1 codes)
            WMI_MAP.put("5RS", "Downeaster");
            // Draggin' P, INC (1 codes)
            WMI_MAP.put("513", "Draggin' P, INC");
            // Dragon Esp (2 codes)
            WMI_MAP.put("1UN", "Dragon Esp");
            WMI_MAP.put("591", "Dragon Esp");
            // Dragonfly (1 codes)
            WMI_MAP.put("7P3", "Dragonfly");
            // Dream Fly (1 codes)
            WMI_MAP.put("H3B", "Dream Fly");
            // Dream Haven (1 codes)
            WMI_MAP.put("6P6", "Dream Haven");
            // Dressen Custom Trailers (1 codes)
            WMI_MAP.put("4GB", "Dressen Custom Trailers");
            // Dri-Doc INC (1 codes)
            WMI_MAP.put("4U8", "Dri-Doc INC");
            // Dryair 2000 Inc. (1 codes)
            WMI_MAP.put("2DR", "Dryair 2000 Inc.");
            // Drydock (1 codes)
            WMI_MAP.put("1DD", "Drydock");
            // Ducati (4 codes)
            WMI_MAP.put("ML0", "Ducati");
            WMI_MAP.put("ZDG", "Ducati");
            WMI_MAP.put("ZDL", "Ducati");
            WMI_MAP.put("ZDM", "Ducati");
            // Durabuilt (1 codes)
            WMI_MAP.put("5ZM", "Durabuilt");
            // Durabull Trailers (1 codes)
            WMI_MAP.put("7TE", "Durabull Trailers");
            // Durahaul (1 codes)
            WMI_MAP.put("3F8", "Durahaul");
            // Duramex (1 codes)
            WMI_MAP.put("73V", "Duramex");
            // Duruxx (1 codes)
            WMI_MAP.put("59G", "Duruxx");
            // Dutchmen Manufacturing (1 codes)
            WMI_MAP.put("47C", "Dutchmen Manufacturing");
            // Dynamite  (1 codes)
            WMI_MAP.put("7R6", "Dynamite ");
            // Dynamite Manufacturing (1 codes)
            WMI_MAP.put("72V", "Dynamite Manufacturing");
            // Dynasty Electric Car (1 codes)
            WMI_MAP.put("2DN", "Dynasty Electric Car");
            // Dynaweld, Inc. (1 codes)
            WMI_MAP.put("4U1", "Dynaweld, Inc.");
            // E & T Utility Trailers (1 codes)
            WMI_MAP.put("4E8", "E & T Utility Trailers");
            // E Ride Pro (1 codes)
            WMI_MAP.put("H2W", "E Ride Pro");
            // E Z Dumper Products LLC (1 codes)
            WMI_MAP.put("5H2", "E Z Dumper Products LLC");
            // E-One (1 codes)
            WMI_MAP.put("4EN", "E-One");
            // E-Ton (1 codes)
            WMI_MAP.put("RFZ", "E-Ton");
            // E-Wagon (1 codes)
            WMI_MAP.put("R8V", "E-Wagon");
            // E-Z Pull Trailers LLC (1 codes)
            WMI_MAP.put("5AR", "E-Z Pull Trailers LLC");
            // E-Z Tow (1 codes)
            WMI_MAP.put("1UW", "E-Z Tow");
            // Eager Beaver (1 codes)
            WMI_MAP.put("112", "Eager Beaver");
            // Eagle (8 codes)
            WMI_MAP.put("1E3", "Eagle");
            WMI_MAP.put("2E3", "Eagle");
            WMI_MAP.put("2XM", "Eagle");
            WMI_MAP.put("3E3", "Eagle");
            WMI_MAP.put("4E3", "Eagle");
            WMI_MAP.put("JE3", "Eagle");
            WMI_MAP.put("JE4", "Eagle");
            WMI_MAP.put("MN3", "Eagle");
            // Eagle Coach Corporation (1 codes)
            WMI_MAP.put("1EU", "Eagle Coach Corporation");
            // Eagle Trailer (1 codes)
            WMI_MAP.put("4JE", "Eagle Trailer");
            // Eagle Trailer Co., INC (1 codes)
            WMI_MAP.put("4ET", "Eagle Trailer Co., INC");
            // Eagle Trailer Manufacturing (1 codes)
            WMI_MAP.put("184", "Eagle Trailer Manufacturing");
            // Easley Trailer (1 codes)
            WMI_MAP.put("4AU", "Easley Trailer");
            // East Manufacturing Corp. (1 codes)
            WMI_MAP.put("1E1", "East Manufacturing Corp.");
            // East Tennessee Trailers LLC (1 codes)
            WMI_MAP.put("5KX", "East Tennessee Trailers LLC");
            // East Texas Longhorn Trailers, LLC (1 codes)
            WMI_MAP.put("5J2", "East Texas Longhorn Trailers, LLC");
            // East Texas Trailers (1 codes)
            WMI_MAP.put("58S", "East Texas Trailers");
            // East Texas Trailers S.a. De C.v. (1 codes)
            WMI_MAP.put("3FJ", "East Texas Trailers S.a. De C.v.");
            // Eaz-Lift Spring Corporation (1 codes)
            WMI_MAP.put("46E", "Eaz-Lift Spring Corporation");
            // Ebc (1 codes)
            WMI_MAP.put("7U3", "Ebc");
            // Echo Accessories (1 codes)
            WMI_MAP.put("ADC", "Echo Accessories");
            // Echo Trailer (1 codes)
            WMI_MAP.put("5PS", "Echo Trailer");
            // Eclipse Recreational Vehicles, INC (1 codes)
            WMI_MAP.put("5LZ", "Eclipse Recreational Vehicles, INC");
            // Eco Motor Company (1 codes)
            WMI_MAP.put("51D", "Eco Motor Company");
            // Eco-Cart (1 codes)
            WMI_MAP.put("7U5", "Eco-Cart");
            // Ecocruise (1 codes)
            WMI_MAP.put("L0X", "Ecocruise");
            // Econoline Trailer, INC (1 codes)
            WMI_MAP.put("42E", "Econoline Trailer, INC");
            // Ecooter (1 codes)
            WMI_MAP.put("HD1", "Ecooter");
            // Ed Trailers (1 codes)
            WMI_MAP.put("3LH", "Ed Trailers");
            // Edge-EV (1 codes)
            WMI_MAP.put("7VH", "Edge-EV");
            // Eglmotor (2 codes)
            WMI_MAP.put("LG0", "Eglmotor");
            WMI_MAP.put("LX8", "Eglmotor");
            // Eischen Manufacturing Co, Inc. (1 codes)
            WMI_MAP.put("44F", "Eischen Manufacturing Co, Inc.");
            // Ekomoto (1 codes)
            WMI_MAP.put("R3C", "Ekomoto");
            // Electra Meccanica Vehicles Corp. (1 codes)
            WMI_MAP.put("2EZ", "Electra Meccanica Vehicles Corp.");
            // Electric City Motors, North America (1 codes)
            WMI_MAP.put("5XB", "Electric City Motors, North America");
            // Electric Cycle Co (1 codes)
            WMI_MAP.put("5K0", "Electric Cycle Co");
            // Elgin Enterprises, Inc. (1 codes)
            WMI_MAP.put("5ML", "Elgin Enterprises, Inc.");
            // Eli (1 codes)
            WMI_MAP.put("H1M", "Eli");
            // Eliha (1 codes)
            WMI_MAP.put("73Y", "Eliha");
            // Elite (1 codes)
            WMI_MAP.put("7J3", "Elite");
            // Elite Cargo Trailers (1 codes)
            WMI_MAP.put("7SL", "Elite Cargo Trailers");
            // Elite Electric Vehicle (1 codes)
            WMI_MAP.put("7TL", "Elite Electric Vehicle");
            // Elite Trailer Manufacturing (1 codes)
            WMI_MAP.put("5MK", "Elite Trailer Manufacturing");
            // Eljo Industries Inc. (1 codes)
            WMI_MAP.put("2EP", "Eljo Industries Inc.");
            // Elms (1 codes)
            WMI_MAP.put("7RZ", "Elms");
            // Elyx Smart (1 codes)
            WMI_MAP.put("R4N", "Elyx Smart");
            // Emb Incorporated (1 codes)
            WMI_MAP.put("4ZM", "Emb Incorporated");
            // Ember Recreational Vehicles, INC (1 codes)
            WMI_MAP.put("7RV", "Ember Recreational Vehicles, INC");
            // Embuggy (1 codes)
            WMI_MAP.put("L83", "Embuggy");
            // Emove (1 codes)
            WMI_MAP.put("R4X", "Emove");
            // Empire Cargo Trailers (1 codes)
            WMI_MAP.put("7F8", "Empire Cargo Trailers");
            // Empire Rv's Inc. (1 codes)
            WMI_MAP.put("47Y", "Empire Rv's Inc.");
            // Enduramax (1 codes)
            WMI_MAP.put("5UE", "Enduramax");
            // Engtian (1 codes)
            WMI_MAP.put("R41", "Engtian");
            // Ennis Trailer Mfg (1 codes)
            WMI_MAP.put("5F6", "Ennis Trailer Mfg");
            // Envirotech Vehicles (2 codes)
            WMI_MAP.put("R3W", "Envirotech Vehicles");
            WMI_MAP.put("R8B", "Envirotech Vehicles");
            // Equi-Trek (1 codes)
            WMI_MAP.put("SBD", "Equi-Trek");
            // Equibuilt LLC Trailer (1 codes)
            WMI_MAP.put("11U", "Equibuilt LLC Trailer");
            // Equus Automotive (1 codes)
            WMI_MAP.put("52S", "Equus Automotive");
            // Eriba (1 codes)
            WMI_MAP.put("2EW", "Eriba");
            // Esarati Electric Technologies Corp (1 codes)
            WMI_MAP.put("5F5", "Esarati Electric Technologies Corp");
            // Escape (1 codes)
            WMI_MAP.put("4EZ", "Escape");
            // Escort Trailer Corp. (1 codes)
            WMI_MAP.put("405", "Escort Trailer Corp.");
            // Esomoto (1 codes)
            WMI_MAP.put("SLJ", "Esomoto");
            // Etofoodcarts (1 codes)
            WMI_MAP.put("H2N", "Etofoodcarts");
            // Europe - Italy (1 codes)
            WMI_MAP.put("ZN0", "Europe - Italy");
            // Eva 406 (1 codes)
            WMI_MAP.put("7MF", "Eva 406");
            // Evans Steel Fabrications, Inc. (1 codes)
            WMI_MAP.put("472", "Evans Steel Fabrications, Inc.");
            // Evergreen Recreational Vehicles (1 codes)
            WMI_MAP.put("5ZW", "Evergreen Recreational Vehicles");
            // Evolution (1 codes)
            WMI_MAP.put("7MZ", "Evolution");
            // Evolution (evolution Electric Vehicles, Inc.) (1 codes)
            WMI_MAP.put("594", "Evolution (evolution Electric Vehicles, Inc.)");
            // Evolve Motorcycles (1 codes)
            WMI_MAP.put("552", "Evolve Motorcycles");
            // Evt (1 codes)
            WMI_MAP.put("RF8", "Evt");
            // Excalibur Automobile Corporation (2 codes)
            WMI_MAP.put("1XA", "Excalibur Automobile Corporation");
            WMI_MAP.put("5EN", "Excalibur Automobile Corporation");
            // Excelsior-Henderson Motorcycles (1 codes)
            WMI_MAP.put("5EH", "Excelsior-Henderson Motorcycles");
            // Exigis, Inc. (1 codes)
            WMI_MAP.put("LEX", "Exigis, Inc.");
            // Explorer Van Company (1 codes)
            WMI_MAP.put("5EV", "Explorer Van Company");
            // Express Trailers INC (1 codes)
            WMI_MAP.put("5GL", "Express Trailers INC");
            // Extreme Engineering Inc. (1 codes)
            WMI_MAP.put("5DB", "Extreme Engineering Inc.");
            // Extreme Road & Trail (1 codes)
            WMI_MAP.put("52T", "Extreme Road & Trail");
            // Extreme Trailer (1 codes)
            WMI_MAP.put("557", "Extreme Trailer");
            // Extreme Trailers (1 codes)
            WMI_MAP.put("5XV", "Extreme Trailers");
            // Extreme Trailers LLC (1 codes)
            WMI_MAP.put("7VG", "Extreme Trailers LLC");
            // Extreme Warrior RVS Of Idaho (1 codes)
            WMI_MAP.put("53A", "Extreme Warrior RVS Of Idaho");
            // Exxiss (1 codes)
            WMI_MAP.put("4LA", "Exxiss");
            // Ez Loader Custom Boat Trailers (1 codes)
            WMI_MAP.put("1L8", "Ez Loader Custom Boat Trailers");
            // Ez Trac (1 codes)
            WMI_MAP.put("59W", "Ez Trac");
            // Ezgo (1 codes)
            WMI_MAP.put("14V", "Ezgo");
            // F&f (1 codes)
            WMI_MAP.put("7Y1", "F&f");
            // FAW (28 codes)
            WMI_MAP.put("LF1", "FAW");
            WMI_MAP.put("LF3", "FAW");
            WMI_MAP.put("LF5", "FAW");
            WMI_MAP.put("LF7", "FAW");
            WMI_MAP.put("LFA", "FAW");
            WMI_MAP.put("LFB", "FAW");
            WMI_MAP.put("LFC", "FAW");
            WMI_MAP.put("LFD", "FAW");
            WMI_MAP.put("LFE", "FAW");
            WMI_MAP.put("LFF", "FAW");
            WMI_MAP.put("LFG", "FAW");
            WMI_MAP.put("LFH", "FAW");
            WMI_MAP.put("LFJ", "FAW");
            WMI_MAP.put("LFK", "FAW");
            WMI_MAP.put("LFL", "FAW");
            WMI_MAP.put("LFM", "FAW");
            WMI_MAP.put("LFN", "FAW");
            WMI_MAP.put("LFP", "FAW");
            WMI_MAP.put("LFT", "FAW");
            WMI_MAP.put("LFV", "FAW");
            WMI_MAP.put("LFW", "FAW");
            WMI_MAP.put("LFX", "FAW");
            WMI_MAP.put("LFY", "FAW");
            WMI_MAP.put("LFZ", "FAW");
            WMI_MAP.put("LH1", "FAW");
            WMI_MAP.put("LYH", "FAW");
            WMI_MAP.put("LYR", "FAW");
            WMI_MAP.put("LYT", "FAW");
    }

    private static void initWMI3() {
            // FAW Toyota (1 codes)
            WMI_MAP.put("LVH", "FAW Toyota");
            // Fabform Industries (1 codes)
            WMI_MAP.put("58X", "Fabform Industries");
            // Fabri-Remorque Inc. (1 codes)
            WMI_MAP.put("2FG", "Fabri-Remorque Inc.");
            // Fairplay Electric Cars, LLC (1 codes)
            WMI_MAP.put("515", "Fairplay Electric Cars, LLC");
            // Falcon Trailerworks (1 codes)
            WMI_MAP.put("432", "Falcon Trailerworks");
            // Fan (1 codes)
            WMI_MAP.put("1TE", "Fan");
            // Farm Forged (1 codes)
            WMI_MAP.put("72D", "Farm Forged");
            // Farmbilt (1 codes)
            WMI_MAP.put("4KG", "Farmbilt");
            // Fast Cargo LLC (1 codes)
            WMI_MAP.put("7NB", "Fast Cargo LLC");
            // Fast Trac Manufacturing, Inc. (1 codes)
            WMI_MAP.put("5JE", "Fast Trac Manufacturing, Inc.");
            // Faymonville (2 codes)
            WMI_MAP.put("YAF", "Faymonville");
            WMI_MAP.put("YAM", "Faymonville");
            // Featherlite Trailers (1 codes)
            WMI_MAP.put("4FG", "Featherlite Trailers");
            // Felling Trailers (1 codes)
            WMI_MAP.put("5FT", "Felling Trailers");
            // Fengling (1 codes)
            WMI_MAP.put("HT5", "Fengling");
            // Ferocity Industries (1 codes)
            WMI_MAP.put("52D", "Ferocity Industries");
            // Ferrari (3 codes)
            WMI_MAP.put("ZDF", "Ferrari");
            WMI_MAP.put("ZFF", "Ferrari");
            WMI_MAP.put("ZSG", "Ferrari");
            // Ff (1 codes)
            WMI_MAP.put("7G0", "Ff");
            // Fiat (51 codes)
            WMI_MAP.put("3E4", "Fiat");
            WMI_MAP.put("93W", "Fiat");
            WMI_MAP.put("9BD", "Fiat");
            WMI_MAP.put("MCA", "Fiat");
            WMI_MAP.put("SUF", "Fiat");
            WMI_MAP.put("VYF", "Fiat");
            WMI_MAP.put("ZBA", "Fiat");
            WMI_MAP.put("ZBB", "Fiat");
            WMI_MAP.put("ZBC", "Fiat");
            WMI_MAP.put("ZBD", "Fiat");
            WMI_MAP.put("ZBE", "Fiat");
            WMI_MAP.put("ZBF", "Fiat");
            WMI_MAP.put("ZBG", "Fiat");
            WMI_MAP.put("ZBH", "Fiat");
            WMI_MAP.put("ZBJ", "Fiat");
            WMI_MAP.put("ZBK", "Fiat");
            WMI_MAP.put("ZBL", "Fiat");
            WMI_MAP.put("ZBM", "Fiat");
            WMI_MAP.put("ZBN", "Fiat");
            WMI_MAP.put("ZBP", "Fiat");
            WMI_MAP.put("ZBR", "Fiat");
            WMI_MAP.put("ZBS", "Fiat");
            WMI_MAP.put("ZBT", "Fiat");
            WMI_MAP.put("ZBU", "Fiat");
            WMI_MAP.put("ZBV", "Fiat");
            WMI_MAP.put("ZBW", "Fiat");
            WMI_MAP.put("ZBX", "Fiat");
            WMI_MAP.put("ZBY", "Fiat");
            WMI_MAP.put("ZBZ", "Fiat");
            WMI_MAP.put("ZFA", "Fiat");
            WMI_MAP.put("ZFB", "Fiat");
            WMI_MAP.put("ZFC", "Fiat");
            WMI_MAP.put("ZFD", "Fiat");
            WMI_MAP.put("ZFE", "Fiat");
            WMI_MAP.put("ZFG", "Fiat");
            WMI_MAP.put("ZFH", "Fiat");
            WMI_MAP.put("ZFJ", "Fiat");
            WMI_MAP.put("ZFK", "Fiat");
            WMI_MAP.put("ZFL", "Fiat");
            WMI_MAP.put("ZFM", "Fiat");
            WMI_MAP.put("ZFN", "Fiat");
            WMI_MAP.put("ZFP", "Fiat");
            WMI_MAP.put("ZFR", "Fiat");
            WMI_MAP.put("ZFS", "Fiat");
            WMI_MAP.put("ZFT", "Fiat");
            WMI_MAP.put("ZFU", "Fiat");
            WMI_MAP.put("ZFV", "Fiat");
            WMI_MAP.put("ZFW", "Fiat");
            WMI_MAP.put("ZFX", "Fiat");
            WMI_MAP.put("ZFY", "Fiat");
            WMI_MAP.put("ZFZ", "Fiat");
            // Fireside Recreational Vehicles (1 codes)
            WMI_MAP.put("4FE", "Fireside Recreational Vehicles");
            // First Products INC (1 codes)
            WMI_MAP.put("198", "First Products INC");
            // Fishing Holdings, LLC (1 codes)
            WMI_MAP.put("567", "Fishing Holdings, LLC");
            // Fisker (3 codes)
            WMI_MAP.put("514", "Fisker");
            WMI_MAP.put("VCF", "Fisker");
            WMI_MAP.put("YH4", "Fisker");
            // Fitzgerald (1 codes)
            WMI_MAP.put("7UF", "Fitzgerald");
            // Fitzgerald Industries INC (1 codes)
            WMI_MAP.put("7JV", "Fitzgerald Industries INC");
            // Five Star Trailers (1 codes)
            WMI_MAP.put("3CW", "Five Star Trailers");
            // Fleetwing Travelers, Inc. (1 codes)
            WMI_MAP.put("1LX", "Fleetwing Travelers, Inc.");
            // Fleetwood Enterprises (3 codes)
            WMI_MAP.put("3EB", "Fleetwood Enterprises");
            WMI_MAP.put("5FA", "Fleetwood Enterprises");
            WMI_MAP.put("5FB", "Fleetwood Enterprises");
            // Fleetwood Enterprises (avion) (2 codes)
            WMI_MAP.put("1EE", "Fleetwood Enterprises (avion)");
            WMI_MAP.put("2EE", "Fleetwood Enterprises (avion)");
            // Fleetwood Enterprises (caribou) (2 codes)
            WMI_MAP.put("1EJ", "Fleetwood Enterprises (caribou)");
            WMI_MAP.put("2EJ", "Fleetwood Enterprises (caribou)");
            // Fleetwood Enterprises (elkhorn) (2 codes)
            WMI_MAP.put("1EK", "Fleetwood Enterprises (elkhorn)");
            WMI_MAP.put("2EK", "Fleetwood Enterprises (elkhorn)");
            // Fleetwood Enterprises (mallard) (2 codes)
            WMI_MAP.put("1EF", "Fleetwood Enterprises (mallard)");
            WMI_MAP.put("2EF", "Fleetwood Enterprises (mallard)");
            // Fleetwood Enterprises (park Models) (2 codes)
            WMI_MAP.put("1EH", "Fleetwood Enterprises (park Models)");
            WMI_MAP.put("2EH", "Fleetwood Enterprises (park Models)");
            // Fleetwood Enterprises (prowler) (2 codes)
            WMI_MAP.put("1EC", "Fleetwood Enterprises (prowler)");
            WMI_MAP.put("2EC", "Fleetwood Enterprises (prowler)");
            // Fleetwood Enterprises (savanna) (2 codes)
            WMI_MAP.put("1EG", "Fleetwood Enterprises (savanna)");
            WMI_MAP.put("2EG", "Fleetwood Enterprises (savanna)");
            // Fleetwood Enterprises (terry) (2 codes)
            WMI_MAP.put("1EA", "Fleetwood Enterprises (terry)");
            WMI_MAP.put("2EA", "Fleetwood Enterprises (terry)");
            // Fleetwood Enterprises (wildnerness) (2 codes)
            WMI_MAP.put("1ED", "Fleetwood Enterprises (wildnerness)");
            WMI_MAP.put("2ED", "Fleetwood Enterprises (wildnerness)");
            // Fleetwood Enterprises, Inc. (angler) (2 codes)
            WMI_MAP.put("1EL", "Fleetwood Enterprises, Inc. (angler)");
            WMI_MAP.put("2EL", "Fleetwood Enterprises, Inc. (angler)");
            // Fleetwood Enterprises, Inc. (westport) (2 codes)
            WMI_MAP.put("1EM", "Fleetwood Enterprises, Inc. (westport)");
            WMI_MAP.put("2EM", "Fleetwood Enterprises, Inc. (westport)");
            // Fleetwood Folding Trailer (pioneer) (1 codes)
            WMI_MAP.put("4CP", "Fleetwood Folding Trailer (pioneer)");
            // Fleetwood Folding Trailers (16 codes)
            WMI_MAP.put("1EB", "Fleetwood Folding Trailers");
            WMI_MAP.put("4CA", "Fleetwood Folding Trailers");
            WMI_MAP.put("4CB", "Fleetwood Folding Trailers");
            WMI_MAP.put("4CF", "Fleetwood Folding Trailers");
            WMI_MAP.put("4CG", "Fleetwood Folding Trailers");
            WMI_MAP.put("4CJ", "Fleetwood Folding Trailers");
            WMI_MAP.put("4CK", "Fleetwood Folding Trailers");
            WMI_MAP.put("4CL", "Fleetwood Folding Trailers");
            WMI_MAP.put("4CM", "Fleetwood Folding Trailers");
            WMI_MAP.put("4CN", "Fleetwood Folding Trailers");
            WMI_MAP.put("4CT", "Fleetwood Folding Trailers");
            WMI_MAP.put("4CU", "Fleetwood Folding Trailers");
            WMI_MAP.put("4CV", "Fleetwood Folding Trailers");
            WMI_MAP.put("4CW", "Fleetwood Folding Trailers");
            WMI_MAP.put("4CX", "Fleetwood Folding Trailers");
            WMI_MAP.put("4CY", "Fleetwood Folding Trailers");
            // Fleetwood Rv, Inc. (1 codes)
            WMI_MAP.put("54R", "Fleetwood Rv, Inc.");
            // Flex-King (1 codes)
            WMI_MAP.put("4OG", "Flex-King");
            // Flistar (1 codes)
            WMI_MAP.put("R78", "Flistar");
            // Floe International (1 codes)
            WMI_MAP.put("4L4", "Floe International");
            // Flxible (1 codes)
            WMI_MAP.put("1GF", "Flxible");
            // Fly E-Bike (2 codes)
            WMI_MAP.put("7TY", "Fly E-Bike");
            WMI_MAP.put("7US", "Fly E-Bike");
            // Foldtrailer Ltd. (1 codes)
            WMI_MAP.put("YXF", "Foldtrailer Ltd.");
            // Fontaine Specialized INC (1 codes)
            WMI_MAP.put("4LF", "Fontaine Specialized INC");
            // Fontaine Trailer (1 codes)
            WMI_MAP.put("1R1", "Fontaine Trailer");
            // Fontaine Trailer Co. (4 codes)
            WMI_MAP.put("13N", "Fontaine Trailer Co.");
            WMI_MAP.put("57J", "Fontaine Trailer Co.");
            WMI_MAP.put("5SV", "Fontaine Trailer Co.");
            WMI_MAP.put("5TR", "Fontaine Trailer Co.");
            // Force (1 codes)
            WMI_MAP.put("MCF", "Force");
            // Ford (93 codes)
            WMI_MAP.put("177", "Ford");
            WMI_MAP.put("1F1", "Ford");
            WMI_MAP.put("1F2", "Ford");
            WMI_MAP.put("1F3", "Ford");
            WMI_MAP.put("1F4", "Ford");
            WMI_MAP.put("1F5", "Ford");
            WMI_MAP.put("1F6", "Ford");
            WMI_MAP.put("1F7", "Ford");
            WMI_MAP.put("1F8", "Ford");
            WMI_MAP.put("1F9", "Ford");
            WMI_MAP.put("1FA", "Ford");
            WMI_MAP.put("1FB", "Ford");
            WMI_MAP.put("1FC", "Ford");
            WMI_MAP.put("1FD", "Ford");
            WMI_MAP.put("1FM", "Ford");
            WMI_MAP.put("1FT", "Ford");
            WMI_MAP.put("1FU", "Ford");
            WMI_MAP.put("1FV", "Ford");
            WMI_MAP.put("1ZV", "Ford");
            WMI_MAP.put("2FA", "Ford");
            WMI_MAP.put("2FB", "Ford");
            WMI_MAP.put("2FC", "Ford");
            WMI_MAP.put("2FD", "Ford");
            WMI_MAP.put("2FM", "Ford");
            WMI_MAP.put("2FT", "Ford");
            WMI_MAP.put("2FU", "Ford");
            WMI_MAP.put("2FV", "Ford");
            WMI_MAP.put("2FW", "Ford");
            WMI_MAP.put("2FZ", "Ford");
            WMI_MAP.put("3FA", "Ford");
            WMI_MAP.put("3FB", "Ford");
            WMI_MAP.put("3FC", "Ford");
            WMI_MAP.put("3FD", "Ford");
            WMI_MAP.put("3FE", "Ford");
            WMI_MAP.put("3FM", "Ford");
            WMI_MAP.put("3FN", "Ford");
            WMI_MAP.put("3FR", "Ford");
            WMI_MAP.put("3FT", "Ford");
            WMI_MAP.put("5LD", "Ford");
            WMI_MAP.put("6F1", "Ford");
            WMI_MAP.put("6FP", "Ford");
            WMI_MAP.put("9BF", "Ford");
            WMI_MAP.put("JC2", "Ford");
            WMI_MAP.put("LT0", "Ford");
            WMI_MAP.put("LT8", "Ford");
            WMI_MAP.put("LT9", "Ford");
            WMI_MAP.put("LTA", "Ford");
            WMI_MAP.put("LTB", "Ford");
            WMI_MAP.put("LTC", "Ford");
            WMI_MAP.put("LTD", "Ford");
            WMI_MAP.put("LTE", "Ford");
            WMI_MAP.put("LTF", "Ford");
            WMI_MAP.put("LTG", "Ford");
            WMI_MAP.put("LTH", "Ford");
            WMI_MAP.put("LTJ", "Ford");
            WMI_MAP.put("LTK", "Ford");
            WMI_MAP.put("LTL", "Ford");
            WMI_MAP.put("LTM", "Ford");
            WMI_MAP.put("LTN", "Ford");
            WMI_MAP.put("LTP", "Ford");
            WMI_MAP.put("LTR", "Ford");
            WMI_MAP.put("LTS", "Ford");
            WMI_MAP.put("LTT", "Ford");
            WMI_MAP.put("LTU", "Ford");
            WMI_MAP.put("LTV", "Ford");
            WMI_MAP.put("LTW", "Ford");
            WMI_MAP.put("LTX", "Ford");
            WMI_MAP.put("LTY", "Ford");
            WMI_MAP.put("LTZ", "Ford");
            WMI_MAP.put("LVS", "Ford");
            WMI_MAP.put("MAJ", "Ford");
            WMI_MAP.put("NM0", "Ford");
            WMI_MAP.put("SDF", "Ford");
            WMI_MAP.put("SFA", "Ford");
            WMI_MAP.put("SFB", "Ford");
            WMI_MAP.put("SFC", "Ford");
            WMI_MAP.put("SFF", "Ford");
            WMI_MAP.put("SFG", "Ford");
            WMI_MAP.put("SFH", "Ford");
            WMI_MAP.put("SFJ", "Ford");
            WMI_MAP.put("SFK", "Ford");
            WMI_MAP.put("SFL", "Ford");
            WMI_MAP.put("SFN", "Ford");
            WMI_MAP.put("SFP", "Ford");
            WMI_MAP.put("SFR", "Ford");
            WMI_MAP.put("SFS", "Ford");
            WMI_MAP.put("VS6", "Ford");
            WMI_MAP.put("VTW", "Ford");
            WMI_MAP.put("WF0", "Ford");
            WMI_MAP.put("WF1", "Ford");
            WMI_MAP.put("XTF", "Ford");
            WMI_MAP.put("XUX", "Ford");
            WMI_MAP.put("XW7", "Ford");
            // Ford Motor Company Of New Zealand (1 codes)
            WMI_MAP.put("7A5", "Ford Motor Company Of New Zealand");
            // Forest River (4 codes)
            WMI_MAP.put("4X4", "Forest River");
            WMI_MAP.put("5NH", "Forest River");
            WMI_MAP.put("5ZT", "Forest River");
            WMI_MAP.put("7L5", "Forest River");
            // Forst (1 codes)
            WMI_MAP.put("SE3", "Forst");
            // Fortunesport Ves (1 codes)
            WMI_MAP.put("56N", "Fortunesport Ves");
            // Four Winds International Corporation (1 codes)
            WMI_MAP.put("4EU", "Four Winds International Corporation");
            // Four Winns (2 codes)
            WMI_MAP.put("42K", "Four Winns");
            WMI_MAP.put("566", "Four Winns");
            // Fourstar Trailers (1 codes)
            WMI_MAP.put("4F5", "Fourstar Trailers");
            // Fox Trailers (1 codes)
            WMI_MAP.put("5DE", "Fox Trailers");
            // Fraker Manufacturing Co. (1 codes)
            WMI_MAP.put("4KP", "Fraker Manufacturing Co.");
            // Franklin Electric Co INC (1 codes)
            WMI_MAP.put("7MC", "Franklin Electric Co INC");
            // Freedom Outdoor Products (1 codes)
            WMI_MAP.put("1FY", "Freedom Outdoor Products");
            // Freedom Scooters (1 codes)
            WMI_MAP.put("LKX", "Freedom Scooters");
            // Freedom Trailers INC (1 codes)
            WMI_MAP.put("4EP", "Freedom Trailers INC");
            // Freedom Trailers, LLC (1 codes)
            WMI_MAP.put("5WK", "Freedom Trailers, LLC");
            // Freight Rover (1 codes)
            WMI_MAP.put("SAS", "Freight Rover");
            // Freightliner (17 codes)
            WMI_MAP.put("2WK", "Freightliner");
            WMI_MAP.put("3AK", "Freightliner");
            WMI_MAP.put("3AL", "Freightliner");
            WMI_MAP.put("3BH", "Freightliner");
            WMI_MAP.put("3BJ", "Freightliner");
            WMI_MAP.put("3FF", "Freightliner");
            WMI_MAP.put("AFV", "Freightliner");
            WMI_MAP.put("KFB", "Freightliner");
            WMI_MAP.put("RSA", "Freightliner");
            WMI_MAP.put("RSB", "Freightliner");
            WMI_MAP.put("W1H", "Freightliner");
            WMI_MAP.put("W2W", "Freightliner");
            WMI_MAP.put("W2X", "Freightliner");
            WMI_MAP.put("W2Y", "Freightliner");
            WMI_MAP.put("W2Z", "Freightliner");
            WMI_MAP.put("WCD", "Freightliner");
            WMI_MAP.put("WYB", "Freightliner");
            // Friesen Trailers (1 codes)
            WMI_MAP.put("7LR", "Friesen Trailers");
            // Friesen Welding (1 codes)
            WMI_MAP.put("4WF", "Friesen Welding");
            // Frog (1 codes)
            WMI_MAP.put("7PN", "Frog");
            // Frontier Cargo (1 codes)
            WMI_MAP.put("5SW", "Frontier Cargo");
            // Frontier RV (2 codes)
            WMI_MAP.put("5KD", "Frontier RV");
            WMI_MAP.put("5VL", "Frontier RV");
            // Fruehauf Inc. (1 codes)
            WMI_MAP.put("7SM", "Fruehauf Inc.");
            // Fuego (1 codes)
            WMI_MAP.put("LRS", "Fuego");
            // Fuel Hog Trailers LLC (1 codes)
            WMI_MAP.put("7WG", "Fuel Hog Trailers LLC");
            // Fulu (1 codes)
            WMI_MAP.put("SJJ", "Fulu");
            // Fusion (1 codes)
            WMI_MAP.put("7SX", "Fusion");
            // Futura Trailers Limited (1 codes)
            WMI_MAP.put("6ZF", "Futura Trailers Limited");
            // Fuzion Motorcycles (1 codes)
            WMI_MAP.put("5YU", "Fuzion Motorcycles");
            // GAC (13 codes)
            WMI_MAP.put("LGJ", "GAC");
            WMI_MAP.put("LGK", "GAC");
            WMI_MAP.put("LGL", "GAC");
            WMI_MAP.put("LGN", "GAC");
            WMI_MAP.put("LGP", "GAC");
            WMI_MAP.put("LGR", "GAC");
            WMI_MAP.put("LGS", "GAC");
            WMI_MAP.put("LGT", "GAC");
            WMI_MAP.put("LGU", "GAC");
            WMI_MAP.put("LGY", "GAC");
            WMI_MAP.put("LGZ", "GAC");
            WMI_MAP.put("LMG", "GAC");
            WMI_MAP.put("LWV", "GAC");
            // GAC Honda (1 codes)
            WMI_MAP.put("LHG", "GAC Honda");
            // GAC Toyota (1 codes)
            WMI_MAP.put("LVG", "GAC Toyota");
            // GM (9 codes)
            WMI_MAP.put("LAG", "GM");
            WMI_MAP.put("LAL", "GM");
            WMI_MAP.put("LAN", "GM");
            WMI_MAP.put("LAR", "GM");
            WMI_MAP.put("MA6", "GM");
            WMI_MAP.put("MCB", "GM");
            WMI_MAP.put("X9L", "GM");
            WMI_MAP.put("XUF", "GM");
            WMI_MAP.put("XUU", "GM");
            // GMC (24 codes)
            WMI_MAP.put("1G5", "GMC");
            WMI_MAP.put("1GJ", "GMC");
            WMI_MAP.put("1GK", "GMC");
            WMI_MAP.put("1GT", "GMC");
            WMI_MAP.put("2C0", "GMC");
            WMI_MAP.put("2CT", "GMC");
            WMI_MAP.put("2G0", "GMC");
            WMI_MAP.put("2G5", "GMC");
            WMI_MAP.put("2GD", "GMC");
            WMI_MAP.put("2GH", "GMC");
            WMI_MAP.put("2GJ", "GMC");
            WMI_MAP.put("2GK", "GMC");
            WMI_MAP.put("2GT", "GMC");
            WMI_MAP.put("3G7", "GMC");
            WMI_MAP.put("3GD", "GMC");
            WMI_MAP.put("3GK", "GMC");
            WMI_MAP.put("3GT", "GMC");
            WMI_MAP.put("4G5", "GMC");
            WMI_MAP.put("4GD", "GMC");
            WMI_MAP.put("4KD", "GMC");
            WMI_MAP.put("5G3", "GMC");
            WMI_MAP.put("7GZ", "GMC");
            WMI_MAP.put("J8D", "GMC");
            WMI_MAP.put("JGT", "GMC");
            // Gaea (1 codes)
            WMI_MAP.put("R2W", "Gaea");
            // Gaia (1 codes)
            WMI_MAP.put("R5B", "Gaia");
            // Gamble Trailers INC (1 codes)
            WMI_MAP.put("4LR", "Gamble Trailers INC");
            // Garden State Chassis Remanufacturing INC (1 codes)
            WMI_MAP.put("48Z", "Garden State Chassis Remanufacturing INC");
            // Garia (1 codes)
            WMI_MAP.put("UJG", "Garia");
            // Gator (1 codes)
            WMI_MAP.put("2RG", "Gator");
            // Gator Made (1 codes)
            WMI_MAP.put("4Z1", "Gator Made");
            // Gck Industrial (1 codes)
            WMI_MAP.put("RPG", "Gck Industrial");
            // Geely (7 codes)
            WMI_MAP.put("LB2", "Geely");
            WMI_MAP.put("LB3", "Geely");
            WMI_MAP.put("LT2", "Geely");
            WMI_MAP.put("LT5", "Geely");
            WMI_MAP.put("LT7", "Geely");
            WMI_MAP.put("LYP", "Geely");
            WMI_MAP.put("LYV", "Geely");
            // Gelimex Jsc (1 codes)
            WMI_MAP.put("RL7", "Gelimex Jsc");
            // Gem (1 codes)
            WMI_MAP.put("5AS", "Gem");
            // Generac Mobile Products, LLC (1 codes)
            WMI_MAP.put("7FS", "Generac Mobile Products, LLC");
            // General Automotive Corporation (1 codes)
            WMI_MAP.put("14X", "General Automotive Corporation");
            // General Coach (1 codes)
            WMI_MAP.put("2GL", "General Coach");
            // General Motors (2 codes)
            WMI_MAP.put("SDG", "General Motors");
            WMI_MAP.put("VSD", "General Motors");
            // General Motors Europe (1 codes)
            WMI_MAP.put("SED", "General Motors Europe");
            // General Rich Enterprises (1 codes)
            WMI_MAP.put("5VS", "General Rich Enterprises");
            // General Trailer Mfg, Inc. (1 codes)
            WMI_MAP.put("4GE", "General Trailer Mfg, Inc.");
            // Genesis (1 codes)
            WMI_MAP.put("KMY", "Genesis");
            // Genesis Supreme Rv, INC (1 codes)
            WMI_MAP.put("7HN", "Genesis Supreme Rv, INC");
            // Genesis Trailers Inc. (2 codes)
            WMI_MAP.put("5KY", "Genesis Trailers Inc.");
            WMI_MAP.put("7M7", "Genesis Trailers Inc.");
            // Genie Manufacturing, Inc. (1 codes)
            WMI_MAP.put("5D8", "Genie Manufacturing, Inc.");
            // Genuine Scooters (1 codes)
            WMI_MAP.put("RFV", "Genuine Scooters");
            // Genze (1 codes)
            WMI_MAP.put("58D", "Genze");
            // Geo (3 codes)
            WMI_MAP.put("1G9", "Geo");
            WMI_MAP.put("2G9", "Geo");
            WMI_MAP.put("JGC", "Geo");
            // Georgia Wholesale Trailers (1 codes)
            WMI_MAP.put("7HE", "Georgia Wholesale Trailers");
            // Gg Trailers (1 codes)
            WMI_MAP.put("3EY", "Gg Trailers");
            // Ghostev (1 codes)
            WMI_MAP.put("7XU", "Ghostev");
            // Giddy Up (1 codes)
            WMI_MAP.put("7TK", "Giddy Up");
            // Gilera (2 codes)
            WMI_MAP.put("ZGH", "Gilera");
            WMI_MAP.put("ZGR", "Gilera");
            // Giles RV (1 codes)
            WMI_MAP.put("5L0", "Giles RV");
            // Gillig (2 codes)
            WMI_MAP.put("15G", "Gillig");
            WMI_MAP.put("46G", "Gillig");
            // Gilpin's Welding & Machine Works, Inc. (1 codes)
            WMI_MAP.put("491", "Gilpin's Welding & Machine Works, Inc.");
            // Ginetta (1 codes)
            WMI_MAP.put("SSG", "Ginetta");
            // Gladiator Custom Trailers, Inc. (1 codes)
            WMI_MAP.put("5MN", "Gladiator Custom Trailers, Inc.");
            // Glassstream Trailers, Inc. (1 codes)
            WMI_MAP.put("1DY", "Glassstream Trailers, Inc.");
            // Glendale RV (1 codes)
            WMI_MAP.put("2GR", "Glendale RV");
            // Global Factory Products, INC (1 codes)
            WMI_MAP.put("LN2", "Global Factory Products, INC");
            // Global Generation Cult (1 codes)
            WMI_MAP.put("WGG", "Global Generation Cult");
            // Global Motorsport Group (1 codes)
            WMI_MAP.put("4B7", "Global Motorsport Group");
            // Globe Trailer Manufacturing (1 codes)
            WMI_MAP.put("44R", "Globe Trailer Manufacturing");
            // Glv, LLC (1 codes)
            WMI_MAP.put("AG2", "Glv, LLC");
            // Go Chassis (1 codes)
            WMI_MAP.put("73J", "Go Chassis");
            // Go Play (1 codes)
            WMI_MAP.put("58T", "Go Play");
            // Goat Bikes (1 codes)
            WMI_MAP.put("S56", "Goat Bikes");
            // Gold Star Trailer (1 codes)
            WMI_MAP.put("4HL", "Gold Star Trailer");
            // Golden Arm Trailers, LLC (1 codes)
            WMI_MAP.put("7S8", "Golden Arm Trailers, LLC");
            // Golden Eagle Trailer Manufacturing & Welding Works (1 codes)
            WMI_MAP.put("47X", "Golden Eagle Trailer Manufacturing & Welding Works");
            // Goldhofer (1 codes)
            WMI_MAP.put("WG0", "Goldhofer");
            // Good Time (1 codes)
            WMI_MAP.put("1VD", "Good Time");
            // Goodguys Trailers LLC (1 codes)
            WMI_MAP.put("7TT", "Goodguys Trailers LLC");
            // Gooseneck Trailer Mfg.,co, INC (1 codes)
            WMI_MAP.put("16G", "Gooseneck Trailer Mfg.,co, INC");
            // Gorilla (1 codes)
            WMI_MAP.put("7TB", "Gorilla");
            // Govecs (1 codes)
            WMI_MAP.put("SVE", "Govecs");
            // Gps Trailers (2 codes)
            WMI_MAP.put("7LF", "Gps Trailers");
            WMI_MAP.put("7PZ", "Gps Trailers");
            // Grand Design Recreational (1 codes)
            WMI_MAP.put("573", "Grand Design Recreational");
            // Grandview (1 codes)
            WMI_MAP.put("7NS", "Grandview");
            // Granite Industries (1 codes)
            WMI_MAP.put("7UM", "Granite Industries");
            // Great Dane Trailers (1 codes)
            WMI_MAP.put("1GR", "Great Dane Trailers");
            // Great Lakes Cargo (1 codes)
            WMI_MAP.put("5MB", "Great Lakes Cargo");
            // Great Northern Trailer Works (1 codes)
            WMI_MAP.put("5VK", "Great Northern Trailer Works");
            // Great Wall (4 codes)
            WMI_MAP.put("LB5", "Great Wall");
            WMI_MAP.put("LB6", "Great Wall");
            WMI_MAP.put("LGW", "Great Wall");
            WMI_MAP.put("LZL", "Great Wall");
            // Green 4 U Inc. (1 codes)
            WMI_MAP.put("7HP", "Green 4 U Inc.");
            // Greenfield Trailers (1 codes)
            WMI_MAP.put("5RL", "Greenfield Trailers");
            // Greenfist (1 codes)
            WMI_MAP.put("R8R", "Greenfist");
            // Greengo Tek (1 codes)
            WMI_MAP.put("522", "Greengo Tek");
            // Greenkraft (1 codes)
            WMI_MAP.put("5ZU", "Greenkraft");
            // Greenman Machinery Group(hk)limited (1 codes)
            WMI_MAP.put("R1S", "Greenman Machinery Group(hk)limited");
            // Greentech Automotive (1 codes)
            WMI_MAP.put("53Y", "Greentech Automotive");
            // Griffin Trailer (chubbs) (1 codes)
            WMI_MAP.put("56W", "Griffin Trailer (chubbs)");
            // Gruau (1 codes)
            WMI_MAP.put("VFT", "Gruau");
            // Grubb Trailers, Inc. (1 codes)
            WMI_MAP.put("1X3", "Grubb Trailers, Inc.");
            // Grumman Olson (1 codes)
            WMI_MAP.put("1GX", "Grumman Olson");
            // Grupo Industrial Tres Estrellas (1 codes)
            WMI_MAP.put("3GH", "Grupo Industrial Tres Estrellas");
            // Grupo Remolques Del Norte (1 codes)
            WMI_MAP.put("3BZ", "Grupo Remolques Del Norte");
            // Gsk (1 codes)
            WMI_MAP.put("7LC", "Gsk");
            // Guang Chuan (1 codes)
            WMI_MAP.put("H7Y", "Guang Chuan");
            // Guangzhou (1 codes)
            WMI_MAP.put("LYG", "Guangzhou");
            // Guangzhou Panyu Haojian Motorcycle Industry Co., LTD (1 codes)
            WMI_MAP.put("LP6", "Guangzhou Panyu Haojian Motorcycle Industry Co., LTD");
            // Gulf Stream Coach, Inc. (1 codes)
            WMI_MAP.put("1NL", "Gulf Stream Coach, Inc.");
            // Gy Device (1 codes)
            WMI_MAP.put("SF3", "Gy Device");
            // Gypsi Mae Trailers (1 codes)
            WMI_MAP.put("7S0", "Gypsi Mae Trailers");
            // H & H Trailer Sw (1 codes)
            WMI_MAP.put("5UL", "H & H Trailer Sw");
            // H & H Trailers (1 codes)
            WMI_MAP.put("533", "H & H Trailers");
            // H & S Manufacturing Co INC (1 codes)
            WMI_MAP.put("4UL", "H & S Manufacturing Co INC");
            // H L Enterprise Inc. (1 codes)
            WMI_MAP.put("54A", "H L Enterprise Inc.");
    }

    private static void initWMI4() {
            // H&h Trailer Co (1 codes)
            WMI_MAP.put("4J6", "H&h Trailer Co");
            // Hanbird (1 codes)
            WMI_MAP.put("R5H", "Hanbird");
            // Hansheng (1 codes)
            WMI_MAP.put("R3F", "Hansheng");
            // Haonuo (1 codes)
            WMI_MAP.put("LRY", "Haonuo");
            // Harbeck  (1 codes)
            WMI_MAP.put("WHR", "Harbeck ");
            // Harbinger (1 codes)
            WMI_MAP.put("7ZN", "Harbinger");
            // Harley-Davidson (7 codes)
            WMI_MAP.put("1HD", "Harley-Davidson");
            WMI_MAP.put("5HD", "Harley-Davidson");
            WMI_MAP.put("932", "Harley-Davidson");
            WMI_MAP.put("HDR", "Harley-Davidson");
            WMI_MAP.put("LBB", "Harley-Davidson");
            WMI_MAP.put("MBL", "Harley-Davidson");
            WMI_MAP.put("MLY", "Harley-Davidson");
            // Harmar , Inc. (1 codes)
            WMI_MAP.put("4HZ", "Harmar , Inc.");
            // Harrod Equipment LLC Dba Bluegrass Trailer Mfg (1 codes)
            WMI_MAP.put("57T", "Harrod Equipment LLC Dba Bluegrass Trailer Mfg");
            // Haul-About (1 codes)
            WMI_MAP.put("7P6", "Haul-About");
            // Haulmark (5 codes)
            WMI_MAP.put("7K5", "Haulmark");
            WMI_MAP.put("7K8", "Haulmark");
            WMI_MAP.put("7KB", "Haulmark");
            WMI_MAP.put("7KD", "Haulmark");
            WMI_MAP.put("7KV", "Haulmark");
            // Haulrite Of Four Corners, Inc. (1 codes)
            WMI_MAP.put("5UP", "Haulrite Of Four Corners, Inc.");
            // Haval (1 codes)
            WMI_MAP.put("LZK", "Haval");
            // Hawke Trailers Sc, INC (1 codes)
            WMI_MAP.put("7PW", "Hawke Trailers Sc, INC");
            // Hawkeye Eagle (1 codes)
            WMI_MAP.put("1VF", "Hawkeye Eagle");
            // Hawkline LLC (1 codes)
            WMI_MAP.put("5LP", "Hawkline LLC");
            // Hbt Smokers (1 codes)
            WMI_MAP.put("7JS", "Hbt Smokers");
            // Hd Trailer (1 codes)
            WMI_MAP.put("7LK", "Hd Trailer");
            // Heil Trailer International (3 codes)
            WMI_MAP.put("1HL", "Heil Trailer International");
            WMI_MAP.put("3H4", "Heil Trailer International");
            WMI_MAP.put("5HT", "Heil Trailer International");
            // Heli (1 codes)
            WMI_MAP.put("R8N", "Heli");
            // Hendrickson (1 codes)
            WMI_MAP.put("11H", "Hendrickson");
            // Henred Fruehauf (1 codes)
            WMI_MAP.put("AAH", "Henred Fruehauf");
            // Hensim (1 codes)
            WMI_MAP.put("LUA", "Hensim");
            // Her Chee (1 codes)
            WMI_MAP.put("LA2", "Her Chee");
            // Hercules Ajax (1 codes)
            WMI_MAP.put("1AJ", "Hercules Ajax");
            // Hercules Enterprises Llc. (1 codes)
            WMI_MAP.put("5K8", "Hercules Enterprises Llc.");
            // Heritage (1 codes)
            WMI_MAP.put("4HM", "Heritage");
            // Heritage Custom Trailers (2 codes)
            WMI_MAP.put("4AP", "Heritage Custom Trailers");
            WMI_MAP.put("7Y8", "Heritage Custom Trailers");
            // Hero (22 codes)
            WMI_MAP.put("MD9", "Hero");
            WMI_MAP.put("MDA", "Hero");
            WMI_MAP.put("MDB", "Hero");
            WMI_MAP.put("MDC", "Hero");
            WMI_MAP.put("MDD", "Hero");
            WMI_MAP.put("MDE", "Hero");
            WMI_MAP.put("MDF", "Hero");
            WMI_MAP.put("MDG", "Hero");
            WMI_MAP.put("MDH", "Hero");
            WMI_MAP.put("MDK", "Hero");
            WMI_MAP.put("MDL", "Hero");
            WMI_MAP.put("MDM", "Hero");
            WMI_MAP.put("MDN", "Hero");
            WMI_MAP.put("MDP", "Hero");
            WMI_MAP.put("MDR", "Hero");
            WMI_MAP.put("MDS", "Hero");
            WMI_MAP.put("MDT", "Hero");
            WMI_MAP.put("MDU", "Hero");
            WMI_MAP.put("MDV", "Hero");
            WMI_MAP.put("MDW", "Hero");
            WMI_MAP.put("MDX", "Hero");
            WMI_MAP.put("MDY", "Hero");
            // Hero Trailers (1 codes)
            WMI_MAP.put("7YL", "Hero Trailers");
            // High Country Cargo, LLC (1 codes)
            WMI_MAP.put("7FW", "High Country Cargo, LLC");
            // High Country Trailer Manufacturing, LLC (1 codes)
            WMI_MAP.put("7P5", "High Country Trailer Manufacturing, LLC");
            // High Tide Trailers (1 codes)
            WMI_MAP.put("7ZC", "High Tide Trailers");
            // Highland (1 codes)
            WMI_MAP.put("1L3", "Highland");
            // Hill And Smith, Inc. (1 codes)
            WMI_MAP.put("7L3", "Hill And Smith, Inc.");
            // Hillcrest Trailers (1 codes)
            WMI_MAP.put("7X8", "Hillcrest Trailers");
            // Hillsboro Industries (1 codes)
            WMI_MAP.put("1TH", "Hillsboro Industries");
            // Hiniker (1 codes)
            WMI_MAP.put("5P7", "Hiniker");
            // Hino (9 codes)
            WMI_MAP.put("2AY", "Hino");
            WMI_MAP.put("2AZ", "Hino");
            WMI_MAP.put("5PV", "Hino");
            WMI_MAP.put("7H4", "Hino");
            WMI_MAP.put("JH6", "Hino");
            WMI_MAP.put("JH7", "Hino");
            WMI_MAP.put("JH8", "Hino");
            WMI_MAP.put("JHC", "Hino");
            WMI_MAP.put("JHH", "Hino");
            // Hipower Systems (1 codes)
            WMI_MAP.put("7UW", "Hipower Systems");
            // Hisun Motors Corp.,usa (2 codes)
            WMI_MAP.put("20D", "Hisun Motors Corp.,usa");
            WMI_MAP.put("7GJ", "Hisun Motors Corp.,usa");
            // Hitch-Point Trailers (1 codes)
            WMI_MAP.put("7ZF", "Hitch-Point Trailers");
            // Hitchco, Inc. (1 codes)
            WMI_MAP.put("40H", "Hitchco, Inc.");
            // Hitong Motors (1 codes)
            WMI_MAP.put("5RD", "Hitong Motors");
            // Hlt Trailers (1 codes)
            WMI_MAP.put("4H1", "Hlt Trailers");
            // Hm Trailas Y Remolques (1 codes)
            WMI_MAP.put("3GJ", "Hm Trailas Y Remolques");
            // Hme (1 codes)
            WMI_MAP.put("44K", "Hme");
            // Hog Hauler INC (1 codes)
            WMI_MAP.put("1NB", "Hog Hauler INC");
            // Hoiro (1 codes)
            WMI_MAP.put("R4F", "Hoiro");
            // Holden (4 codes)
            WMI_MAP.put("5G8", "Holden");
            WMI_MAP.put("6G1", "Holden");
            WMI_MAP.put("6H8", "Holden");
            WMI_MAP.put("KL3", "Holden");
            // Holden Industries, INC (1 codes)
            WMI_MAP.put("12H", "Holden Industries, INC");
            // Holiday Rambler (2 codes)
            WMI_MAP.put("1KB", "Holiday Rambler");
            WMI_MAP.put("51U", "Holiday Rambler");
            // Holmes Enterprises (1 codes)
            WMI_MAP.put("5LV", "Holmes Enterprises");
            // Holsclaw Bros. INC (1 codes)
            WMI_MAP.put("1HN", "Holsclaw Bros. INC");
            // Holt Trailer Mfg. & Sales (1 codes)
            WMI_MAP.put("4C0", "Holt Trailer Mfg. & Sales");
            // Homesteader (1 codes)
            WMI_MAP.put("5HA", "Homesteader");
            // Homier Distributing INC (1 codes)
            WMI_MAP.put("5R3", "Homier Distributing INC");
            // Honda (101 codes)
            WMI_MAP.put("19X", "Honda");
            WMI_MAP.put("1H4", "Honda");
            WMI_MAP.put("1HF", "Honda");
            WMI_MAP.put("1HG", "Honda");
            WMI_MAP.put("1HH", "Honda");
            WMI_MAP.put("2HG", "Honda");
            WMI_MAP.put("2HJ", "Honda");
            WMI_MAP.put("2HK", "Honda");
            WMI_MAP.put("3CZ", "Honda");
            WMI_MAP.put("3DH", "Honda");
            WMI_MAP.put("3GP", "Honda");
            WMI_MAP.put("3H1", "Honda");
            WMI_MAP.put("3HD", "Honda");
            WMI_MAP.put("3HG", "Honda");
            WMI_MAP.put("3HM", "Honda");
            WMI_MAP.put("478", "Honda");
            WMI_MAP.put("4S6", "Honda");
            WMI_MAP.put("4S7", "Honda");
            WMI_MAP.put("5FN", "Honda");
            WMI_MAP.put("5FP", "Honda");
            WMI_MAP.put("5FR", "Honda");
            WMI_MAP.put("5J6", "Honda");
            WMI_MAP.put("5J7", "Honda");
            WMI_MAP.put("5KB", "Honda");
            WMI_MAP.put("5YH", "Honda");
            WMI_MAP.put("5YP", "Honda");
            WMI_MAP.put("5YR", "Honda");
            WMI_MAP.put("7FA", "Honda");
            WMI_MAP.put("93H", "Honda");
            WMI_MAP.put("9C2", "Honda");
            WMI_MAP.put("JH1", "Honda");
            WMI_MAP.put("JH2", "Honda");
            WMI_MAP.put("JH3", "Honda");
            WMI_MAP.put("JH5", "Honda");
            WMI_MAP.put("JHA", "Honda");
            WMI_MAP.put("JHB", "Honda");
            WMI_MAP.put("JHD", "Honda");
            WMI_MAP.put("JHE", "Honda");
            WMI_MAP.put("JHF", "Honda");
            WMI_MAP.put("JHG", "Honda");
            WMI_MAP.put("JHL", "Honda");
            WMI_MAP.put("JHM", "Honda");
            WMI_MAP.put("LUC", "Honda");
            WMI_MAP.put("LUD", "Honda");
            WMI_MAP.put("LUE", "Honda");
            WMI_MAP.put("LUF", "Honda");
            WMI_MAP.put("LUG", "Honda");
            WMI_MAP.put("LUH", "Honda");
            WMI_MAP.put("LUJ", "Honda");
            WMI_MAP.put("LUK", "Honda");
            WMI_MAP.put("LUL", "Honda");
            WMI_MAP.put("LUM", "Honda");
            WMI_MAP.put("LUN", "Honda");
            WMI_MAP.put("LUP", "Honda");
            WMI_MAP.put("LUR", "Honda");
            WMI_MAP.put("LUS", "Honda");
            WMI_MAP.put("LUT", "Honda");
            WMI_MAP.put("LUU", "Honda");
            WMI_MAP.put("LUV", "Honda");
            WMI_MAP.put("LUW", "Honda");
            WMI_MAP.put("LUX", "Honda");
            WMI_MAP.put("LUY", "Honda");
            WMI_MAP.put("LUZ", "Honda");
            WMI_MAP.put("MAK", "Honda");
            WMI_MAP.put("MCR", "Honda");
            WMI_MAP.put("MLH", "Honda");
            WMI_MAP.put("RLH", "Honda");
            WMI_MAP.put("SAH", "Honda");
            WMI_MAP.put("SDH", "Honda");
            WMI_MAP.put("SH0", "Honda");
            WMI_MAP.put("SHA", "Honda");
            WMI_MAP.put("SHB", "Honda");
            WMI_MAP.put("SHC", "Honda");
            WMI_MAP.put("SHD", "Honda");
            WMI_MAP.put("SHE", "Honda");
            WMI_MAP.put("SHF", "Honda");
            WMI_MAP.put("SHG", "Honda");
            WMI_MAP.put("SHH", "Honda");
            WMI_MAP.put("SHJ", "Honda");
            WMI_MAP.put("SHK", "Honda");
            WMI_MAP.put("SHL", "Honda");
            WMI_MAP.put("SHM", "Honda");
            WMI_MAP.put("SHN", "Honda");
            WMI_MAP.put("SHP", "Honda");
            WMI_MAP.put("SHR", "Honda");
            WMI_MAP.put("SHS", "Honda");
            WMI_MAP.put("SHT", "Honda");
            WMI_MAP.put("SHU", "Honda");
            WMI_MAP.put("SHV", "Honda");
            WMI_MAP.put("SHW", "Honda");
            WMI_MAP.put("SHX", "Honda");
            WMI_MAP.put("SHY", "Honda");
            WMI_MAP.put("SHZ", "Honda");
            WMI_MAP.put("SSH", "Honda");
            WMI_MAP.put("VTK", "Honda");
            WMI_MAP.put("VTM", "Honda");
            WMI_MAP.put("VTN", "Honda");
            WMI_MAP.put("YH2", "Honda");
            WMI_MAP.put("ZCH", "Honda");
            WMI_MAP.put("ZDC", "Honda");
            WMI_MAP.put("ZKH", "Honda");
            // Hongdou Group Chituma Motorcycle Company (1 codes)
            WMI_MAP.put("LE6", "Hongdou Group Chituma Motorcycle Company");
            // Hongdu (1 codes)
            WMI_MAP.put("R2L", "Hongdu");
            // Honlu (1 codes)
            WMI_MAP.put("R6C", "Honlu");
            // Honor Lsv (1 codes)
            WMI_MAP.put("7VN", "Honor Lsv");
            // Hook & Line Cargo LLC (1 codes)
            WMI_MAP.put("7YW", "Hook & Line Cargo LLC");
            // Hoosier Trailers (1 codes)
            WMI_MAP.put("51H", "Hoosier Trailers");
            // Hop Trailers (1 codes)
            WMI_MAP.put("4HH", "Hop Trailers");
            // Horizon Trailers (3 codes)
            WMI_MAP.put("3EW", "Horizon Trailers");
            WMI_MAP.put("3H7", "Horizon Trailers");
            WMI_MAP.put("713", "Horizon Trailers");
            // Hornet Industries, Inc. (1 codes)
            WMI_MAP.put("48K", "Hornet Industries, Inc.");
            // Horse Creek Manufacturing (1 codes)
            WMI_MAP.put("5BS", "Horse Creek Manufacturing");
            // Horton Iron Works (1 codes)
            WMI_MAP.put("5UU", "Horton Iron Works");
            // Horton Vans (1 codes)
            WMI_MAP.put("5E2", "Horton Vans");
            // Horwin (1 codes)
            WMI_MAP.put("R45", "Horwin");
            // Hoss Custom Trailers (1 codes)
            WMI_MAP.put("4PF", "Hoss Custom Trailers");
            // Hot Summer Industries (1 codes)
            WMI_MAP.put("5BX", "Hot Summer Industries");
            // Houston Marine (1 codes)
            WMI_MAP.put("1VB", "Houston Marine");
            // Hsu Dragon Technology Co., Ltd. (1 codes)
            WMI_MAP.put("HB3", "Hsu Dragon Technology Co., Ltd.");
            // Ht (1 codes)
            WMI_MAP.put("7V4", "Ht");
            // Htc Trailers (2 codes)
            WMI_MAP.put("590", "Htc Trailers");
            WMI_MAP.put("7UY", "Htc Trailers");
            // Huanghai (1 codes)
            WMI_MAP.put("LL6", "Huanghai");
            // Huawin (1 codes)
            WMI_MAP.put("L8X", "Huawin");
            // Hudson Brothers (1 codes)
            WMI_MAP.put("10H", "Hudson Brothers");
            // Hughes Springs Custom Trailers (1 codes)
            WMI_MAP.put("4HV", "Hughes Springs Custom Trailers");
            // Hull Porter Trailers, Inc. (1 codes)
            WMI_MAP.put("50J", "Hull Porter Trailers, Inc.");
            // Hull Trailers (1 codes)
            WMI_MAP.put("53M", "Hull Trailers");
            // Hummer (5 codes)
            WMI_MAP.put("137", "Hummer");
            WMI_MAP.put("5GN", "Hummer");
            WMI_MAP.put("5GR", "Hummer");
            WMI_MAP.put("5GT", "Hummer");
            WMI_MAP.put("ADM", "Hummer");
            // Hunter Automotive Group, INC (1 codes)
            WMI_MAP.put("5ES", "Hunter Automotive Group, INC");
            // Hunter Technology INC (1 codes)
            WMI_MAP.put("2HZ", "Hunter Technology INC");
            // Hunter Trailers (1 codes)
            WMI_MAP.put("3FH", "Hunter Trailers");
            // Husqvarna (26 codes)
            WMI_MAP.put("VBK", "Husqvarna");
            WMI_MAP.put("YUA", "Husqvarna");
            WMI_MAP.put("YUB", "Husqvarna");
            WMI_MAP.put("YUC", "Husqvarna");
            WMI_MAP.put("YUD", "Husqvarna");
            WMI_MAP.put("YUE", "Husqvarna");
            WMI_MAP.put("YUF", "Husqvarna");
            WMI_MAP.put("YUG", "Husqvarna");
            WMI_MAP.put("YUH", "Husqvarna");
            WMI_MAP.put("YUJ", "Husqvarna");
            WMI_MAP.put("YUK", "Husqvarna");
            WMI_MAP.put("YUL", "Husqvarna");
            WMI_MAP.put("YUM", "Husqvarna");
            WMI_MAP.put("YUN", "Husqvarna");
            WMI_MAP.put("YUP", "Husqvarna");
            WMI_MAP.put("YUR", "Husqvarna");
            WMI_MAP.put("YUS", "Husqvarna");
            WMI_MAP.put("YUT", "Husqvarna");
            WMI_MAP.put("YUU", "Husqvarna");
            WMI_MAP.put("YUV", "Husqvarna");
            WMI_MAP.put("YUW", "Husqvarna");
            WMI_MAP.put("YUX", "Husqvarna");
            WMI_MAP.put("YUY", "Husqvarna");
            WMI_MAP.put("YUZ", "Husqvarna");
            WMI_MAP.put("ZDH", "Husqvarna");
            WMI_MAP.put("ZEH", "Husqvarna");
            // Hustler (1 codes)
            WMI_MAP.put("4DM", "Hustler");
            // Hutchins (1 codes)
            WMI_MAP.put("1U5", "Hutchins");
            // Hy-Line Enterprises (1 codes)
            WMI_MAP.put("19L", "Hy-Line Enterprises");
            // Hyde Drift Boats (1 codes)
            WMI_MAP.put("4WN", "Hyde Drift Boats");
            // Hydra-Sports, Inc. (1 codes)
            WMI_MAP.put("171", "Hydra-Sports, Inc.");
            // Hyosung (1 codes)
            WMI_MAP.put("ZH2", "Hyosung");
            // Hyundai (50 codes)
            WMI_MAP.put("2HM", "Hyundai");
            WMI_MAP.put("3KM", "Hyundai");
            WMI_MAP.put("5NM", "Hyundai");
            WMI_MAP.put("5NP", "Hyundai");
            WMI_MAP.put("5NT", "Hyundai");
            WMI_MAP.put("5X3", "Hyundai");
            WMI_MAP.put("5X4", "Hyundai");
            WMI_MAP.put("5X5", "Hyundai");
            WMI_MAP.put("5X7", "Hyundai");
            WMI_MAP.put("7YA", "Hyundai");
            WMI_MAP.put("9BH", "Hyundai");
            WMI_MAP.put("KM1", "Hyundai");
            WMI_MAP.put("KM2", "Hyundai");
            WMI_MAP.put("KM3", "Hyundai");
            WMI_MAP.put("KM4", "Hyundai");
            WMI_MAP.put("KM5", "Hyundai");
            WMI_MAP.put("KM6", "Hyundai");
            WMI_MAP.put("KM7", "Hyundai");
            WMI_MAP.put("KM8", "Hyundai");
            WMI_MAP.put("KM9", "Hyundai");
            WMI_MAP.put("KMC", "Hyundai");
            WMI_MAP.put("KMD", "Hyundai");
            WMI_MAP.put("KME", "Hyundai");
            WMI_MAP.put("KMF", "Hyundai");
            WMI_MAP.put("KMG", "Hyundai");
            WMI_MAP.put("KMH", "Hyundai");
            WMI_MAP.put("KMJ", "Hyundai");
            WMI_MAP.put("KMK", "Hyundai");
            WMI_MAP.put("KML", "Hyundai");
            WMI_MAP.put("KMN", "Hyundai");
            WMI_MAP.put("KMP", "Hyundai");
            WMI_MAP.put("KMR", "Hyundai");
            WMI_MAP.put("KMS", "Hyundai");
            WMI_MAP.put("KMT", "Hyundai");
            WMI_MAP.put("KMU", "Hyundai");
            WMI_MAP.put("KMV", "Hyundai");
            WMI_MAP.put("KMW", "Hyundai");
            WMI_MAP.put("KMX", "Hyundai");
            WMI_MAP.put("KMZ", "Hyundai");
            WMI_MAP.put("LYY", "Hyundai");
            WMI_MAP.put("LZX", "Hyundai");
            WMI_MAP.put("MAL", "Hyundai");
            WMI_MAP.put("MBH", "Hyundai");
            WMI_MAP.put("PFD", "Hyundai");
            WMI_MAP.put("U5Y", "Hyundai");
            WMI_MAP.put("VTH", "Hyundai");
            WMI_MAP.put("XE0", "Hyundai");
            WMI_MAP.put("XFA", "Hyundai");
            WMI_MAP.put("XUB", "Hyundai");
            WMI_MAP.put("XWK", "Hyundai");
            // Hyundai Steel Industries, Inc. (1 codes)
            WMI_MAP.put("145", "Hyundai Steel Industries, Inc.");
            // Hyundai Translead Trailers (1 codes)
            WMI_MAP.put("3H3", "Hyundai Translead Trailers");
            // I-85 Trailer Manufacturers (1 codes)
            WMI_MAP.put("5A1", "I-85 Trailer Manufacturers");
            // IBC Vehicles (1 codes)
            WMI_MAP.put("ZCA", "IBC Vehicles");
            // Icon EV (1 codes)
            WMI_MAP.put("7R4", "Icon EV");
            // Icon Trailers (1 codes)
            WMI_MAP.put("7PE", "Icon Trailers");
            // Ideal (1 codes)
            WMI_MAP.put("127", "Ideal");
            // Ideal Cargo Inc. (1 codes)
            WMI_MAP.put("2DD", "Ideal Cargo Inc.");
            // Ijoy (1 codes)
            WMI_MAP.put("R1R", "Ijoy");
            // Ikon (1 codes)
            WMI_MAP.put("715", "Ikon");
            // Impac Manufacturing, INC (1 codes)
            WMI_MAP.put("7FK", "Impac Manufacturing, INC");
            // Implementos Agricolas Dos Estellas (1 codes)
            WMI_MAP.put("3GV", "Implementos Agricolas Dos Estellas");
            // Independence Motorcycle Company (1 codes)
            WMI_MAP.put("5E8", "Independence Motorcycle Company");
            // Indian Motorcycle (3 codes)
            WMI_MAP.put("56K", "Indian Motorcycle");
            WMI_MAP.put("5CD", "Indian Motorcycle");
            WMI_MAP.put("5YA", "Indian Motorcycle");
            // Industrias America (1 codes)
            WMI_MAP.put("3EZ", "Industrias America");
            // Industrias Met Gri (1 codes)
            WMI_MAP.put("3M7", "Industrias Met Gri");
            // Ineos (2 codes)
            WMI_MAP.put("SC6", "Ineos");
            WMI_MAP.put("SH7", "Ineos");
            // Infiniti (5 codes)
            WMI_MAP.put("1NX", "Infiniti");
            WMI_MAP.put("5N3", "Infiniti");
            WMI_MAP.put("JNK", "Infiniti");
            WMI_MAP.put("JNR", "Infiniti");
            WMI_MAP.put("JNX", "Infiniti");
            // Inland Trailer (1 codes)
            WMI_MAP.put("3TH", "Inland Trailer");
            // Innocenti (18 codes)
            WMI_MAP.put("ZA2", "Innocenti");
            WMI_MAP.put("ZCJ", "Innocenti");
            WMI_MAP.put("ZCK", "Innocenti");
            WMI_MAP.put("ZCL", "Innocenti");
            WMI_MAP.put("ZCM", "Innocenti");
            WMI_MAP.put("ZCN", "Innocenti");
            WMI_MAP.put("ZCP", "Innocenti");
            WMI_MAP.put("ZCR", "Innocenti");
            WMI_MAP.put("ZCS", "Innocenti");
            WMI_MAP.put("ZCT", "Innocenti");
            WMI_MAP.put("ZCU", "Innocenti");
            WMI_MAP.put("ZCV", "Innocenti");
            WMI_MAP.put("ZCW", "Innocenti");
            WMI_MAP.put("ZCX", "Innocenti");
            WMI_MAP.put("ZCY", "Innocenti");
            WMI_MAP.put("ZCZ", "Innocenti");
            WMI_MAP.put("ZJ2", "Innocenti");
            WMI_MAP.put("ZJN", "Innocenti");
            // Innovative Enterprises (1 codes)
            WMI_MAP.put("4L1", "Innovative Enterprises");
            // Innovative Specialties LLC (1 codes)
            WMI_MAP.put("7PP", "Innovative Specialties LLC");
            // Innovative Trailer (1 codes)
            WMI_MAP.put("5PD", "Innovative Trailer");
            // Innovative Trailer Design Industries (1 codes)
            WMI_MAP.put("2TX", "Innovative Trailer Design Industries");
            // Intech Trailers (1 codes)
            WMI_MAP.put("7H0", "Intech Trailers");
            // Integrity Trailers Inc. (1 codes)
            WMI_MAP.put("55N", "Integrity Trailers Inc.");
            // International (26 codes)
            WMI_MAP.put("1HP", "International");
            WMI_MAP.put("1HS", "International");
            WMI_MAP.put("1HV", "International");
            WMI_MAP.put("2HP", "International");
            WMI_MAP.put("2HS", "International");
            WMI_MAP.put("2HT", "International");
            WMI_MAP.put("2HV", "International");
            WMI_MAP.put("3HA", "International");
            WMI_MAP.put("3HB", "International");
            WMI_MAP.put("3HC", "International");
            WMI_MAP.put("3HR", "International");
            WMI_MAP.put("3HS", "International");
            WMI_MAP.put("3HT", "International");
            WMI_MAP.put("3HV", "International");
            WMI_MAP.put("4DR", "International");
            WMI_MAP.put("4KA", "International");
            WMI_MAP.put("5B4", "International");
            WMI_MAP.put("5RJ", "International");
            WMI_MAP.put("5T4", "International");
            WMI_MAP.put("5UF", "International");
            WMI_MAP.put("7NA", "International");
            WMI_MAP.put("93M", "International");
            WMI_MAP.put("93S", "International");
            WMI_MAP.put("JPA", "International");
            WMI_MAP.put("JPB", "International");
            WMI_MAP.put("JPE", "International");
            // International Trailer (1 codes)
            WMI_MAP.put("1ZF", "International Trailer");
            // Interstate Manufacturing (1 codes)
            WMI_MAP.put("14K", "Interstate Manufacturing");
            // Interstate Manufacturing, Inc. (1 codes)
            WMI_MAP.put("1UK", "Interstate Manufacturing, Inc.");
            // Interstate Trailers, Inc. (1 codes)
            WMI_MAP.put("1JK", "Interstate Trailers, Inc.");
            // Interstate West Corp (1 codes)
            WMI_MAP.put("4RA", "Interstate West Corp");
            // Inti (1 codes)
            WMI_MAP.put("714", "Inti");
            // Intrepid Engineering Group (ieg) (1 codes)
            WMI_MAP.put("5WR", "Intrepid Engineering Group (ieg)");
            // Ipt, INC (1 codes)
            WMI_MAP.put("7G7", "Ipt, INC");
            // Irbitski Mototsicletny Zavod (1 codes)
            WMI_MAP.put("X8J", "Irbitski Mototsicletny Zavod");
            // Iron Bull (1 codes)
            WMI_MAP.put("7WD", "Iron Bull");
            // Iron Craft (1 codes)
            WMI_MAP.put("50B", "Iron Craft");
            // Iron Eagle Trailers (1 codes)
            WMI_MAP.put("5L6", "Iron Eagle Trailers");
            // Iron Hitch Trailers (1 codes)
            WMI_MAP.put("7Y2", "Iron Hitch Trailers");
            // Iron Horse (1 codes)
            WMI_MAP.put("58J", "Iron Horse");
            // Iron Master Mfg. (1 codes)
            WMI_MAP.put("4BL", "Iron Master Mfg.");
            // Iron Panther Incorporated (1 codes)
            WMI_MAP.put("5XA", "Iron Panther Incorporated");
            // Iron Star (1 codes)
            WMI_MAP.put("7U8", "Iron Star");
            // Iron Star(ivan Neufeld Teichroeb) (1 codes)
            WMI_MAP.put("3NT", "Iron Star(ivan Neufeld Teichroeb)");
            // Ironhorse Manufacturing INC (1 codes)
            WMI_MAP.put("5FV", "Ironhorse Manufacturing INC");
            // Ironwolf Trailers (1 codes)
            WMI_MAP.put("7Y5", "Ironwolf Trailers");
            // Isuzu (23 codes)
            WMI_MAP.put("4GT", "Isuzu");
            WMI_MAP.put("4KL", "Isuzu");
            WMI_MAP.put("4NU", "Isuzu");
            WMI_MAP.put("4S1", "Isuzu");
            WMI_MAP.put("4S2", "Isuzu");
            WMI_MAP.put("4S5", "Isuzu");
            WMI_MAP.put("J87", "Isuzu");
            WMI_MAP.put("J8C", "Isuzu");
            WMI_MAP.put("J8T", "Isuzu");
            WMI_MAP.put("JAA", "Isuzu");
            WMI_MAP.put("JAB", "Isuzu");
            WMI_MAP.put("JAC", "Isuzu");
            WMI_MAP.put("JAE", "Isuzu");
            WMI_MAP.put("JAL", "Isuzu");
            WMI_MAP.put("JAM", "Isuzu");
            WMI_MAP.put("JAN", "Isuzu");
            WMI_MAP.put("JAS", "Isuzu");
            WMI_MAP.put("JR2", "Isuzu");
            WMI_MAP.put("LES", "Isuzu");
            WMI_MAP.put("LZD", "Isuzu");
            WMI_MAP.put("LZE", "Isuzu");
            WMI_MAP.put("MCL", "Isuzu");
            WMI_MAP.put("XK9", "Isuzu");
            // Italjet (1 codes)
            WMI_MAP.put("ZET", "Italjet");
            // Iveco (22 codes)
            WMI_MAP.put("SFT", "Iveco");
            WMI_MAP.put("VNE", "Iveco");
            WMI_MAP.put("ZCF", "Iveco");
            WMI_MAP.put("ZGA", "Iveco");
            WMI_MAP.put("ZGB", "Iveco");
            WMI_MAP.put("ZGC", "Iveco");
            WMI_MAP.put("ZGD", "Iveco");
            WMI_MAP.put("ZGE", "Iveco");
            WMI_MAP.put("ZGF", "Iveco");
            WMI_MAP.put("ZGJ", "Iveco");
            WMI_MAP.put("ZGK", "Iveco");
            WMI_MAP.put("ZGL", "Iveco");
    }

    private static void initWMI5() {
            WMI_MAP.put("ZGM", "Iveco");
            WMI_MAP.put("ZGN", "Iveco");
            WMI_MAP.put("ZGP", "Iveco");
            WMI_MAP.put("ZGS", "Iveco");
            WMI_MAP.put("ZGT", "Iveco");
            WMI_MAP.put("ZGV", "Iveco");
            WMI_MAP.put("ZGW", "Iveco");
            WMI_MAP.put("ZGX", "Iveco");
            WMI_MAP.put("ZGY", "Iveco");
            WMI_MAP.put("ZGZ", "Iveco");
            // Ives Motors Corporation (imc) (1 codes)
            WMI_MAP.put("5BJ", "Ives Motors Corporation (imc)");
            // J & C Suppliers (1 codes)
            WMI_MAP.put("7U1", "J & C Suppliers");
            // J & J Marine Services (1 codes)
            WMI_MAP.put("420", "J & J Marine Services");
            // J & L's Cargo Express, Inc. (1 codes)
            WMI_MAP.put("4U0", "J & L's Cargo Express, Inc.");
            // J&c (1 codes)
            WMI_MAP.put("7N7", "J&c");
            // J&j Trailer Star (1 codes)
            WMI_MAP.put("7NN", "J&j Trailer Star");
            // J&l (1 codes)
            WMI_MAP.put("5JL", "J&l");
            // J-10 Trailers (1 codes)
            WMI_MAP.put("13X", "J-10 Trailers");
            // J-Craft Of Canada Ltd. (1 codes)
            WMI_MAP.put("2JC", "J-Craft Of Canada Ltd.");
            // J-J-N Enterprises, Inc. (1 codes)
            WMI_MAP.put("4DS", "J-J-N Enterprises, Inc.");
            // JAC (29 codes)
            WMI_MAP.put("LJ1", "JAC");
            WMI_MAP.put("LJ2", "JAC");
            WMI_MAP.put("LJ3", "JAC");
            WMI_MAP.put("LJ4", "JAC");
            WMI_MAP.put("LJ5", "JAC");
            WMI_MAP.put("LJ8", "JAC");
            WMI_MAP.put("LJ9", "JAC");
            WMI_MAP.put("LJA", "JAC");
            WMI_MAP.put("LJB", "JAC");
            WMI_MAP.put("LJC", "JAC");
            WMI_MAP.put("LJE", "JAC");
            WMI_MAP.put("LJF", "JAC");
            WMI_MAP.put("LJG", "JAC");
            WMI_MAP.put("LJH", "JAC");
            WMI_MAP.put("LJJ", "JAC");
            WMI_MAP.put("LJK", "JAC");
            WMI_MAP.put("LJL", "JAC");
            WMI_MAP.put("LJM", "JAC");
            WMI_MAP.put("LJN", "JAC");
            WMI_MAP.put("LJP", "JAC");
            WMI_MAP.put("LJR", "JAC");
            WMI_MAP.put("LJS", "JAC");
            WMI_MAP.put("LJT", "JAC");
            WMI_MAP.put("LJU", "JAC");
            WMI_MAP.put("LJV", "JAC");
            WMI_MAP.put("LJW", "JAC");
            WMI_MAP.put("LJX", "JAC");
            WMI_MAP.put("LJY", "JAC");
            WMI_MAP.put("LJZ", "JAC");
            // Ja-Mar Mfg. Inc. (1 codes)
            WMI_MAP.put("4AJ", "Ja-Mar Mfg. Inc.");
            // Jackson's Trailers (1 codes)
            WMI_MAP.put("7JN", "Jackson's Trailers");
            // Jaguar (9 codes)
            WMI_MAP.put("99J", "Jaguar");
            WMI_MAP.put("SAD", "Jaguar");
            WMI_MAP.put("SAF", "Jaguar");
            WMI_MAP.put("SAG", "Jaguar");
            WMI_MAP.put("SAJ", "Jaguar");
            WMI_MAP.put("SAK", "Jaguar");
            WMI_MAP.put("SAX", "Jaguar");
            WMI_MAP.put("SDK", "Jaguar");
            WMI_MAP.put("SJR", "Jaguar");
            // Jansteel (1 codes)
            WMI_MAP.put("7PF", "Jansteel");
            // Jawa (1 codes)
            WMI_MAP.put("TLJ", "Jawa");
            // Jdci Enterprises Inc. (1 codes)
            WMI_MAP.put("42X", "Jdci Enterprises Inc.");
            // Jeep (20 codes)
            WMI_MAP.put("1J2", "Jeep");
            WMI_MAP.put("1J3", "Jeep");
            WMI_MAP.put("1J4", "Jeep");
            WMI_MAP.put("1J5", "Jeep");
            WMI_MAP.put("1J6", "Jeep");
            WMI_MAP.put("1J7", "Jeep");
            WMI_MAP.put("1J8", "Jeep");
            WMI_MAP.put("1JC", "Jeep");
            WMI_MAP.put("1JD", "Jeep");
            WMI_MAP.put("1JT", "Jeep");
            WMI_MAP.put("2BC", "Jeep");
            WMI_MAP.put("2BD", "Jeep");
            WMI_MAP.put("2J4", "Jeep");
            WMI_MAP.put("2J5", "Jeep");
            WMI_MAP.put("2J6", "Jeep");
            WMI_MAP.put("3J4", "Jeep");
            WMI_MAP.put("3J5", "Jeep");
            WMI_MAP.put("3J6", "Jeep");
            WMI_MAP.put("4J4", "Jeep");
            WMI_MAP.put("4J8", "Jeep");
            // Jekeen (1 codes)
            WMI_MAP.put("L7Y", "Jekeen");
            // Jet Company Inc. (1 codes)
            WMI_MAP.put("5JN", "Jet Company Inc.");
            // Jfa Trailers (1 codes)
            WMI_MAP.put("3JD", "Jfa Trailers");
            // Jhc (1 codes)
            WMI_MAP.put("R1A", "Jhc");
            // Jialing (1 codes)
            WMI_MAP.put("LAA", "Jialing");
            // Jianbu (1 codes)
            WMI_MAP.put("HL3", "Jianbu");
            // Jiangmen City Huari Group Co. LTD (1 codes)
            WMI_MAP.put("LX6", "Jiangmen City Huari Group Co. LTD");
            // Jiangmen Sino-Hongkong Baotian Motorcycle Industrial Co., Ltd. (1 codes)
            WMI_MAP.put("L82", "Jiangmen Sino-Hongkong Baotian Motorcycle Industrial Co., Ltd.");
            // Jiangsu Jinjie Motor Manufacture Co. (1 codes)
            WMI_MAP.put("LKK", "Jiangsu Jinjie Motor Manufacture Co.");
            // Jiangsu Sinski Vehicle Science & Technology Co. (1 codes)
            WMI_MAP.put("LXE", "Jiangsu Sinski Vehicle Science & Technology Co.");
            // Jianshe (1 codes)
            WMI_MAP.put("R3B", "Jianshe");
            // Jim-Glo Trailers, Trading As Jimglo Trailers (1 codes)
            WMI_MAP.put("44L", "Jim-Glo Trailers, Trading As Jimglo Trailers");
            // Jinhua Regard Manufacturing Company USA (1 codes)
            WMI_MAP.put("A5T", "Jinhua Regard Manufacturing Company USA");
            // Jinhua Shiwei (1 codes)
            WMI_MAP.put("LC3", "Jinhua Shiwei");
            // Jinhua Yongqiang Vehicles Factory (1 codes)
            WMI_MAP.put("L4W", "Jinhua Yongqiang Vehicles Factory");
            // Jinpeng (1 codes)
            WMI_MAP.put("LBU", "Jinpeng");
            // Jlfd Production (fautras Horse Trailers) (1 codes)
            WMI_MAP.put("VME", "Jlfd Production (fautras Horse Trailers)");
            // Jlg Industries (1 codes)
            WMI_MAP.put("5DY", "Jlg Industries");
            // Jma Trailers (1 codes)
            WMI_MAP.put("7Y0", "Jma Trailers");
            // Jnm Equipment (1 codes)
            WMI_MAP.put("JNM", "Jnm Equipment");
            // John Deere (2 codes)
            WMI_MAP.put("17N", "John Deere");
            WMI_MAP.put("1S6", "John Deere");
            // Johnny Pag Motorcycles (1 codes)
            WMI_MAP.put("5LY", "Johnny Pag Motorcycles");
            // Jonway (2 codes)
            WMI_MAP.put("L8Y", "Jonway");
            WMI_MAP.put("LK8", "Jonway");
            // Jt Trailers (1 codes)
            WMI_MAP.put("7NX", "Jt Trailers");
            // Just Trailers LLC (1 codes)
            WMI_MAP.put("7NR", "Just Trailers LLC");
            // K & S Manufacturing, LLC (1 codes)
            WMI_MAP.put("7N1", "K & S Manufacturing, LLC");
            // K & W Load Star (1 codes)
            WMI_MAP.put("4A8", "K & W Load Star");
            // K-Bar Industries, Inc. (1 codes)
            WMI_MAP.put("4K1", "K-Bar Industries, Inc.");
            // K-Trail (1 codes)
            WMI_MAP.put("2RY", "K-Trail");
            // KAMAZ (4 codes)
            WMI_MAP.put("XET", "KAMAZ");
            WMI_MAP.put("XFC", "KAMAZ");
            WMI_MAP.put("XN1", "KAMAZ");
            WMI_MAP.put("XTC", "KAMAZ");
            // KTM (4 codes)
            WMI_MAP.put("ZEA", "KTM");
            WMI_MAP.put("ZEB", "KTM");
            WMI_MAP.put("ZEC", "KTM");
            WMI_MAP.put("ZED", "KTM");
            // Kaab (1 codes)
            WMI_MAP.put("7NZ", "Kaab");
            // Kace Trailers, LLC (1 codes)
            WMI_MAP.put("50W", "Kace Trailers, LLC");
            // Kalmar (1 codes)
            WMI_MAP.put("11V", "Kalmar");
            // Kalyn Siebert (1 codes)
            WMI_MAP.put("5DD", "Kalyn Siebert");
            // Kamplite (1 codes)
            WMI_MAP.put("428", "Kamplite");
            // Kandi (4 codes)
            WMI_MAP.put("5Z8", "Kandi");
            WMI_MAP.put("5ZA", "Kandi");
            WMI_MAP.put("7KZ", "Kandi");
            WMI_MAP.put("7UC", "Kandi");
            // Kar-Tote (1 codes)
            WMI_MAP.put("408", "Kar-Tote");
            // Karavan Trailer (2 codes)
            WMI_MAP.put("186", "Karavan Trailer");
            WMI_MAP.put("5KT", "Karavan Trailer");
            // Kari-Kool (1 codes)
            WMI_MAP.put("141", "Kari-Kool");
            // Karma (1 codes)
            WMI_MAP.put("50G", "Karma");
            // Karsan (1 codes)
            WMI_MAP.put("NLN", "Karsan");
            // Kaufman Trailers Group, LLC (1 codes)
            WMI_MAP.put("7UZ", "Kaufman Trailers Group, LLC");
            // Kaufman Trailers Of Nc (2 codes)
            WMI_MAP.put("15X", "Kaufman Trailers Of Nc");
            WMI_MAP.put("5VG", "Kaufman Trailers Of Nc");
            // Kaufman Trailers Of Ne, Inc. (1 codes)
            WMI_MAP.put("5SH", "Kaufman Trailers Of Ne, Inc.");
            // Kavz (1 codes)
            WMI_MAP.put("XXK", "Kavz");
            // Kawasaki (32 codes)
            WMI_MAP.put("JK1", "Kawasaki");
            WMI_MAP.put("JK8", "Kawasaki");
            WMI_MAP.put("JKA", "Kawasaki");
            WMI_MAP.put("JKB", "Kawasaki");
            WMI_MAP.put("JKR", "Kawasaki");
            WMI_MAP.put("MAA", "Kawasaki");
            WMI_MAP.put("MH4", "Kawasaki");
            WMI_MAP.put("ML5", "Kawasaki");
            WMI_MAP.put("RK6", "Kawasaki");
            WMI_MAP.put("RK7", "Kawasaki");
            WMI_MAP.put("ZKA", "Kawasaki");
            WMI_MAP.put("ZKB", "Kawasaki");
            WMI_MAP.put("ZKC", "Kawasaki");
            WMI_MAP.put("ZKD", "Kawasaki");
            WMI_MAP.put("ZKE", "Kawasaki");
            WMI_MAP.put("ZKF", "Kawasaki");
            WMI_MAP.put("ZKG", "Kawasaki");
            WMI_MAP.put("ZKJ", "Kawasaki");
            WMI_MAP.put("ZKK", "Kawasaki");
            WMI_MAP.put("ZKL", "Kawasaki");
            WMI_MAP.put("ZKM", "Kawasaki");
            WMI_MAP.put("ZKN", "Kawasaki");
            WMI_MAP.put("ZKP", "Kawasaki");
            WMI_MAP.put("ZKR", "Kawasaki");
            WMI_MAP.put("ZKS", "Kawasaki");
            WMI_MAP.put("ZKT", "Kawasaki");
            WMI_MAP.put("ZKU", "Kawasaki");
            WMI_MAP.put("ZKV", "Kawasaki");
            WMI_MAP.put("ZKW", "Kawasaki");
            WMI_MAP.put("ZKX", "Kawasaki");
            WMI_MAP.put("ZKY", "Kawasaki");
            WMI_MAP.put("ZKZ", "Kawasaki");
            // Kayo (1 codes)
            WMI_MAP.put("L6J", "Kayo");
            // Kearney Trailers (1 codes)
            WMI_MAP.put("5LC", "Kearney Trailers");
            // Keeway (1 codes)
            WMI_MAP.put("LRR", "Keeway");
            // Kendon Industries Incorporated (1 codes)
            WMI_MAP.put("4G4", "Kendon Industries Incorporated");
            // Kendon Industries, LLC (1 codes)
            WMI_MAP.put("507", "Kendon Industries, LLC");
            // Kentucky (1 codes)
            WMI_MAP.put("1KK", "Kentucky");
            // Kenworth (11 codes)
            WMI_MAP.put("1NK", "Kenworth");
            WMI_MAP.put("1XK", "Kenworth");
            WMI_MAP.put("2NK", "Kenworth");
            WMI_MAP.put("2XK", "Kenworth");
            WMI_MAP.put("3BK", "Kenworth");
            WMI_MAP.put("3NK", "Kenworth");
            WMI_MAP.put("3NM", "Kenworth");
            WMI_MAP.put("3WK", "Kenworth");
            WMI_MAP.put("3WM", "Kenworth");
            WMI_MAP.put("3XK", "Kenworth");
            WMI_MAP.put("SBV", "Kenworth");
            // Kers (2 codes)
            WMI_MAP.put("7VZ", "Kers");
            WMI_MAP.put("7W0", "Kers");
            // Kia (37 codes)
            WMI_MAP.put("3KP", "Kia");
            WMI_MAP.put("5KJ", "Kia");
            WMI_MAP.put("5KK", "Kia");
            WMI_MAP.put("5KM", "Kia");
            WMI_MAP.put("5XX", "Kia");
            WMI_MAP.put("5XY", "Kia");
            WMI_MAP.put("KN1", "Kia");
            WMI_MAP.put("KN2", "Kia");
            WMI_MAP.put("KN3", "Kia");
            WMI_MAP.put("KN4", "Kia");
            WMI_MAP.put("KN5", "Kia");
            WMI_MAP.put("KN6", "Kia");
            WMI_MAP.put("KN7", "Kia");
            WMI_MAP.put("KN8", "Kia");
            WMI_MAP.put("KN9", "Kia");
            WMI_MAP.put("KNA", "Kia");
            WMI_MAP.put("KNB", "Kia");
            WMI_MAP.put("KNC", "Kia");
            WMI_MAP.put("KND", "Kia");
            WMI_MAP.put("KNE", "Kia");
            WMI_MAP.put("KNF", "Kia");
            WMI_MAP.put("KNG", "Kia");
            WMI_MAP.put("KNH", "Kia");
            WMI_MAP.put("KNJ", "Kia");
            WMI_MAP.put("KNK", "Kia");
            WMI_MAP.put("KNL", "Kia");
            WMI_MAP.put("KNM", "Kia");
            WMI_MAP.put("KNN", "Kia");
            WMI_MAP.put("KNP", "Kia");
            WMI_MAP.put("KNR", "Kia");
            WMI_MAP.put("KNT", "Kia");
            WMI_MAP.put("KNU", "Kia");
            WMI_MAP.put("X9P", "Kia");
            WMI_MAP.put("XEE", "Kia");
            WMI_MAP.put("XKU", "Kia");
            WMI_MAP.put("XU5", "Kia");
            WMI_MAP.put("XWE", "Kia");
            // Kiefer-Built (1 codes)
            WMI_MAP.put("1DV", "Kiefer-Built");
            // Kimberley Kampers  (1 codes)
            WMI_MAP.put("6P1", "Kimberley Kampers ");
            // Kimberley Kampers Pty (1 codes)
            WMI_MAP.put("6J4", "Kimberley Kampers Pty");
            // King American (1 codes)
            WMI_MAP.put("517", "King American");
            // King Hk International Trading Limited (1 codes)
            WMI_MAP.put("R38", "King Hk International Trading Limited");
            // King Of The Road (1 codes)
            WMI_MAP.put("1DR", "King Of The Road");
            // King Trailers (1 codes)
            WMI_MAP.put("4XB", "King Trailers");
            // King Trailers, LLC (1 codes)
            WMI_MAP.put("7ZB", "King Trailers, LLC");
            // King's Traveler, INC (1 codes)
            WMI_MAP.put("44M", "King's Traveler, INC");
            // Kinroad Xintian Motorcycle Manufacture Co. (1 codes)
            WMI_MAP.put("LBX", "Kinroad Xintian Motorcycle Manufacture Co.");
            // Kirk's Trailer Mfg. (1 codes)
            WMI_MAP.put("5AT", "Kirk's Trailer Mfg.");
            // Kiser Welding (1 codes)
            WMI_MAP.put("48G", "Kiser Welding");
            // Kite (1 codes)
            WMI_MAP.put("9VD", "Kite");
            // Kkm Enterprises (1 codes)
            WMI_MAP.put("433", "Kkm Enterprises");
            // Kl Manufacturing LLC (1 codes)
            WMI_MAP.put("7PA", "Kl Manufacturing LLC");
            // Kmt Service Parts INC (1 codes)
            WMI_MAP.put("5HP", "Kmt Service Parts INC");
            // Knievel Motorcycle Manufacturing (1 codes)
            WMI_MAP.put("5YW", "Knievel Motorcycle Manufacturing");
            // Knight Trailers (1 codes)
            WMI_MAP.put("5RR", "Knight Trailers");
            // Kodiak EV (1 codes)
            WMI_MAP.put("7V3", "Kodiak EV");
            // Koenigsegg (2 codes)
            WMI_MAP.put("SJK", "Koenigsegg");
            WMI_MAP.put("YT9", "Koenigsegg");
            // Kollter (1 codes)
            WMI_MAP.put("WTK", "Kollter");
            // Koluman (1 codes)
            WMI_MAP.put("NLF", "Koluman");
            // Komfort Corp. (2 codes)
            WMI_MAP.put("1K4", "Komfort Corp.");
            WMI_MAP.put("1K5", "Komfort Corp.");
            // Korando (1 codes)
            WMI_MAP.put("KPS", "Korando");
            // Kountry Aire (2 codes)
            WMI_MAP.put("1NE", "Kountry Aire");
            WMI_MAP.put("1NF", "Kountry Aire");
            // Kountry Lite (1 codes)
            WMI_MAP.put("1N7", "Kountry Lite");
            // Kove (1 codes)
            WMI_MAP.put("LB7", "Kove");
            // Kraftsman (1 codes)
            WMI_MAP.put("5E7", "Kraftsman");
            // Kriss Mfg. & Machine (1 codes)
            WMI_MAP.put("40T", "Kriss Mfg. & Machine");
            // Kristi Trailer Industries (1 codes)
            WMI_MAP.put("4DK", "Kristi Trailer Industries");
            // Krone Trailer (1 codes)
            WMI_MAP.put("3CX", "Krone Trailer");
            // Kronings (1 codes)
            WMI_MAP.put("UKR", "Kronings");
            // Kross Kountry (1 codes)
            WMI_MAP.put("197", "Kross Kountry");
            // Ktmmex (1 codes)
            WMI_MAP.put("3CG", "Ktmmex");
            // Kuberg (1 codes)
            WMI_MAP.put("TLF", "Kuberg");
            // Kubvan (1 codes)
            WMI_MAP.put("1GW", "Kubvan");
            // Kumpan Electric (1 codes)
            WMI_MAP.put("WEW", "Kumpan Electric");
            // Kuryente Enterprises (1 codes)
            WMI_MAP.put("5VR", "Kuryente Enterprises");
            // Kuzzy (1 codes)
            WMI_MAP.put("3AM", "Kuzzy");
            // Kwik Equipment Sales (1 codes)
            WMI_MAP.put("7W4", "Kwik Equipment Sales");
            // Kwik Kamp (1 codes)
            WMI_MAP.put("4R2", "Kwik Kamp");
            // Ky (1 codes)
            WMI_MAP.put("R2H", "Ky");
            // Kymco (4 codes)
            WMI_MAP.put("LC2", "Kymco");
            WMI_MAP.put("RFB", "Kymco");
            WMI_MAP.put("RGS", "Kymco");
            WMI_MAP.put("RLP", "Kymco");
            // Kässbohrer (1 codes)
            WMI_MAP.put("WKK", "Kässbohrer");
            // L & L Manufacturing (1 codes)
            WMI_MAP.put("45G", "L & L Manufacturing");
            // L & M Machine And Fabrication (1 codes)
            WMI_MAP.put("4LV", "L & M Machine And Fabrication");
            // L&d Trailers (1 codes)
            WMI_MAP.put("4YS", "L&d Trailers");
            // LDV (1 codes)
            WMI_MAP.put("SEY", "LDV");
            // Labarge Products (1 codes)
            WMI_MAP.put("5XJ", "Labarge Products");
            // Lacf (1 codes)
            WMI_MAP.put("UC5", "Lacf");
            // Lacosta Trailers, LLC (1 codes)
            WMI_MAP.put("7UX", "Lacosta Trailers, LLC");
            // Lada (8 codes)
            WMI_MAP.put("X1E", "Lada");
            WMI_MAP.put("X3L", "Lada");
            WMI_MAP.put("XSU", "Lada");
            WMI_MAP.put("XT3", "Lada");
            WMI_MAP.put("XTA", "Lada");
            WMI_MAP.put("XTR", "Lada");
            WMI_MAP.put("XYL", "Lada");
            WMI_MAP.put("XZ9", "Lada");
            // Lafayette County Car Company, LLC (1 codes)
            WMI_MAP.put("5DA", "Lafayette County Car Company, LLC");
            // Lakeland Trailers, Inc. Of Hill City (1 codes)
            WMI_MAP.put("7RN", "Lakeland Trailers, Inc. Of Hill City");
            // Lakes Enterprises (1 codes)
            WMI_MAP.put("57C", "Lakes Enterprises");
            // Lamar (1 codes)
            WMI_MAP.put("3LT", "Lamar");
            // Lamar Trailers (1 codes)
            WMI_MAP.put("5RV", "Lamar Trailers");
            // Lamborghini (3 codes)
            WMI_MAP.put("LZJ", "Lamborghini");
            WMI_MAP.put("ZHW", "Lamborghini");
            WMI_MAP.put("ZPB", "Lamborghini");
            // Lance (1 codes)
            WMI_MAP.put("LE8", "Lance");
            // Lance Camper (1 codes)
            WMI_MAP.put("56Y", "Lance Camper");
            // Lancia (24 codes)
            WMI_MAP.put("2E4", "Lancia");
            WMI_MAP.put("ZLA", "Lancia");
            WMI_MAP.put("ZLB", "Lancia");
            WMI_MAP.put("ZLC", "Lancia");
            WMI_MAP.put("ZLD", "Lancia");
            WMI_MAP.put("ZLE", "Lancia");
            WMI_MAP.put("ZLF", "Lancia");
            WMI_MAP.put("ZLG", "Lancia");
            WMI_MAP.put("ZLH", "Lancia");
            WMI_MAP.put("ZLJ", "Lancia");
            WMI_MAP.put("ZLK", "Lancia");
            WMI_MAP.put("ZLL", "Lancia");
            WMI_MAP.put("ZLM", "Lancia");
            WMI_MAP.put("ZLN", "Lancia");
            WMI_MAP.put("ZLP", "Lancia");
            WMI_MAP.put("ZLR", "Lancia");
            WMI_MAP.put("ZLS", "Lancia");
            WMI_MAP.put("ZLT", "Lancia");
            WMI_MAP.put("ZLU", "Lancia");
            WMI_MAP.put("ZLV", "Lancia");
            WMI_MAP.put("ZLW", "Lancia");
            WMI_MAP.put("ZLX", "Lancia");
            WMI_MAP.put("ZLY", "Lancia");
            WMI_MAP.put("ZLZ", "Lancia");
            // Land (1 codes)
            WMI_MAP.put("7NF", "Land");
            // Land Rover (5 codes)
            WMI_MAP.put("LRZ", "Land Rover");
            WMI_MAP.put("SAL", "Land Rover");
            WMI_MAP.put("SAM", "Land Rover");
            WMI_MAP.put("SAN", "Land Rover");
            WMI_MAP.put("SAP", "Land Rover");
            // Landmark (1 codes)
            WMI_MAP.put("15V", "Landmark");
            // Landoll Corporation (1 codes)
            WMI_MAP.put("1LH", "Landoll Corporation");
            // Langendorf (1 codes)
            WMI_MAP.put("WLA", "Langendorf");
            // Lani (1 codes)
            WMI_MAP.put("72Z", "Lani");
            // Lark United Manufacturing (2 codes)
            WMI_MAP.put("571", "Lark United Manufacturing");
            WMI_MAP.put("5RT", "Lark United Manufacturing");
            // Laverda (2 codes)
            WMI_MAP.put("ZDW", "Laverda");
            WMI_MAP.put("ZEL", "Laverda");
            // Lawrimore Manufacturing (1 codes)
            WMI_MAP.put("5WU", "Lawrimore Manufacturing");
            // Ldj Manufacturing, Inc. (1 codes)
            WMI_MAP.put("56Z", "Ldj Manufacturing, Inc.");
            // Leaf Energy (1 codes)
            WMI_MAP.put("7WK", "Leaf Energy");
            // Lecitrailer S.a (1 codes)
            WMI_MAP.put("VV1", "Lecitrailer S.a");
            // Legacy Forged Trailers LLC (1 codes)
            WMI_MAP.put("742", "Legacy Forged Trailers LLC");
            // Legacy Housing (1 codes)
            WMI_MAP.put("580", "Legacy Housing");
            // Legend (1 codes)
            WMI_MAP.put("5D3", "Legend");
            // Legend Manufacturing INC (1 codes)
            WMI_MAP.put("5WM", "Legend Manufacturing INC");
            // Legion Electric Vehicles (1 codes)
            WMI_MAP.put("7VS", "Legion Electric Vehicles");
            // Leonard Aluminum Utility Buildings (1 codes)
            WMI_MAP.put("5BF", "Leonard Aluminum Utility Buildings");
            // Leopaard (1 codes)
            WMI_MAP.put("LZF", "Leopaard");
            // Les Remorques Laroche (1 codes)
            WMI_MAP.put("2LC", "Les Remorques Laroche");
            // Level Trailers (1 codes)
            WMI_MAP.put("5WL", "Level Trailers");
            // Lexus (5 codes)
            WMI_MAP.put("58A", "Lexus");
            WMI_MAP.put("5TX", "Lexus");
            WMI_MAP.put("JT8", "Lexus");
            WMI_MAP.put("JTH", "Lexus");
            WMI_MAP.put("JTJ", "Lexus");
            // Lgs Chassis, Inc. (1 codes)
            WMI_MAP.put("43N", "Lgs Chassis, Inc.");
            // Lgs Industries (1 codes)
            WMI_MAP.put("53B", "Lgs Industries");
            // Lht Industries (1 codes)
            WMI_MAP.put("1ZL", "Lht Industries");
            // Li Auto (1 codes)
            WMI_MAP.put("LYL", "Li Auto");
            // Li Qian  (1 codes)
            WMI_MAP.put("R56", "Li Qian ");
            // Li Yang (1 codes)
            WMI_MAP.put("LC4", "Li Yang");
            // Liberty (1 codes)
            WMI_MAP.put("5M4", "Liberty");
            // Liberty Outdoors (1 codes)
            WMI_MAP.put("7JU", "Liberty Outdoors");
            // Liberty Trailers LLC (1 codes)
            WMI_MAP.put("7YP", "Liberty Trailers LLC");
            // Lifan (25 codes)
            WMI_MAP.put("LL3", "Lifan");
            WMI_MAP.put("LL8", "Lifan");
            WMI_MAP.put("LLB", "Lifan");
            WMI_MAP.put("LLC", "Lifan");
            WMI_MAP.put("LLD", "Lifan");
            WMI_MAP.put("LLE", "Lifan");
            WMI_MAP.put("LLF", "Lifan");
            WMI_MAP.put("LLG", "Lifan");
            WMI_MAP.put("LLH", "Lifan");
            WMI_MAP.put("LLJ", "Lifan");
            WMI_MAP.put("LLK", "Lifan");
            WMI_MAP.put("LLL", "Lifan");
            WMI_MAP.put("LLM", "Lifan");
            WMI_MAP.put("LLN", "Lifan");
            WMI_MAP.put("LLP", "Lifan");
            WMI_MAP.put("LLR", "Lifan");
            WMI_MAP.put("LLS", "Lifan");
            WMI_MAP.put("LLT", "Lifan");
            WMI_MAP.put("LLU", "Lifan");
            WMI_MAP.put("LLV", "Lifan");
            WMI_MAP.put("LLW", "Lifan");
            WMI_MAP.put("LLX", "Lifan");
            WMI_MAP.put("LLY", "Lifan");
            WMI_MAP.put("LLZ", "Lifan");
            WMI_MAP.put("LSF", "Lifan");
            // Lifan-Vietnam Motor (1 codes)
            WMI_MAP.put("RL8", "Lifan-Vietnam Motor");
            // Lifestyle Luxury (1 codes)
            WMI_MAP.put("586", "Lifestyle Luxury");
            // Lifetime Products, Inc. (1 codes)
            WMI_MAP.put("5SN", "Lifetime Products, Inc.");
            // Lifetrike (1 codes)
            WMI_MAP.put("50S", "Lifetrike");
            // Liftco(service Specialties Of Elkhart In) (1 codes)
            WMI_MAP.put("7ZX", "Liftco(service Specialties Of Elkhart In)");
            // Light Engineering (1 codes)
            WMI_MAP.put("5YB", "Light Engineering");
            // Lighthouse RV Manufacturing (1 codes)
            WMI_MAP.put("52H", "Lighthouse RV Manufacturing");
            // Lightline Products INC (1 codes)
            WMI_MAP.put("130", "Lightline Products INC");
            // Lightning Motors Corp (1 codes)
            WMI_MAP.put("57S", "Lightning Motors Corp");
            // Ligier (1 codes)
            WMI_MAP.put("VFM", "Ligier");
            // Linamar Consumer Products (2 codes)
            WMI_MAP.put("2SS", "Linamar Consumer Products");
            WMI_MAP.put("5Z7", "Linamar Consumer Products");
            // Lincoln (16 codes)
            WMI_MAP.put("1L1", "Lincoln");
            WMI_MAP.put("1L5", "Lincoln");
            WMI_MAP.put("1LJ", "Lincoln");
            WMI_MAP.put("1LN", "Lincoln");
            WMI_MAP.put("2L1", "Lincoln");
            WMI_MAP.put("2L3", "Lincoln");
            WMI_MAP.put("2LJ", "Lincoln");
            WMI_MAP.put("2LM", "Lincoln");
            WMI_MAP.put("2LN", "Lincoln");
            WMI_MAP.put("3LN", "Lincoln");
            WMI_MAP.put("5L1", "Lincoln");
            WMI_MAP.put("5L3", "Lincoln");
            WMI_MAP.put("5L4", "Lincoln");
            WMI_MAP.put("5LM", "Lincoln");
    }

    private static void initWMI6() {
            WMI_MAP.put("5LT", "Lincoln");
            WMI_MAP.put("LZR", "Lincoln");
            // Lindig (1 codes)
            WMI_MAP.put("11X", "Lindig");
            // Linx (1 codes)
            WMI_MAP.put("7VJ", "Linx");
            // Lion (3 codes)
            WMI_MAP.put("2LA", "Lion");
            WMI_MAP.put("2LB", "Lion");
            WMI_MAP.put("7N5", "Lion");
            // Lion Electric Manufacturing USA Inc. (3 codes)
            WMI_MAP.put("7TF", "Lion Electric Manufacturing USA Inc.");
            WMI_MAP.put("7TG", "Lion Electric Manufacturing USA Inc.");
            WMI_MAP.put("7TH", "Lion Electric Manufacturing USA Inc.");
            // Lippert Component (1 codes)
            WMI_MAP.put("5G0", "Lippert Component");
            // Lit Motors (1 codes)
            WMI_MAP.put("587", "Lit Motors");
            // Little Guy Max (1 codes)
            WMI_MAP.put("7RU", "Little Guy Max");
            // Liv Golf Cars (1 codes)
            WMI_MAP.put("50V", "Liv Golf Cars");
            // Livin Lite (1 codes)
            WMI_MAP.put("56D", "Livin Lite");
            // Liya (1 codes)
            WMI_MAP.put("7ZV", "Liya");
            // Load Eaz (2 codes)
            WMI_MAP.put("407", "Load Eaz");
            WMI_MAP.put("4LE", "Load Eaz");
            // Load King (1 codes)
            WMI_MAP.put("5LK", "Load King");
            // Load Max Trailers, LTD (1 codes)
            WMI_MAP.put("5L8", "Load Max Trailers, LTD");
            // Load Pro Trailers (1 codes)
            WMI_MAP.put("52J", "Load Pro Trailers");
            // Load Ready (1 codes)
            WMI_MAP.put("7R7", "Load Ready");
            // Load Rite (2 codes)
            WMI_MAP.put("1PH", "Load Rite");
            WMI_MAP.put("5A4", "Load Rite");
            // Load Trail (1 codes)
            WMI_MAP.put("4ZE", "Load Trail");
            // Load Trail Mx S.a. De C.v. (1 codes)
            WMI_MAP.put("3ES", "Load Trail Mx S.a. De C.v.");
            // Loadmaster Aluminum Boat Trailers, INC (1 codes)
            WMI_MAP.put("4YP", "Loadmaster Aluminum Boat Trailers, INC");
            // Loadmaster Trailer Mfg. (1 codes)
            WMI_MAP.put("4JL", "Loadmaster Trailer Mfg.");
            // Logan Coach (2 codes)
            WMI_MAP.put("1XU", "Logan Coach");
            WMI_MAP.put("59T", "Logan Coach");
            // London Aire (2 codes)
            WMI_MAP.put("1L2", "London Aire");
            WMI_MAP.put("1LF", "London Aire");
            // Londoncoach INC (1 codes)
            WMI_MAP.put("18L", "Londoncoach INC");
            // Lone Star Trailer (1 codes)
            WMI_MAP.put("5VY", "Lone Star Trailer");
            // Lone Wolf Trailer Co. (1 codes)
            WMI_MAP.put("4P7", "Lone Wolf Trailer Co.");
            // Long Neck Trailers (2 codes)
            WMI_MAP.put("173", "Long Neck Trailers");
            WMI_MAP.put("5KG", "Long Neck Trailers");
            // Long Trailer Company (1 codes)
            WMI_MAP.put("1LG", "Long Trailer Company");
            // Lordstown (1 codes)
            WMI_MAP.put("7NY", "Lordstown");
            // Lotus (5 codes)
            WMI_MAP.put("LPE", "Lotus");
            WMI_MAP.put("LT1", "Lotus");
            WMI_MAP.put("SCC", "Lotus");
            WMI_MAP.put("SUL", "Lotus");
            WMI_MAP.put("SUU", "Lotus");
            // Lucid (2 codes)
            WMI_MAP.put("50E", "Lucid");
            WMI_MAP.put("7UU", "Lucid");
            // Lucon (1 codes)
            WMI_MAP.put("7JE", "Lucon");
            // Lund (1 codes)
            WMI_MAP.put("59Y", "Lund");
            // Luyuan (1 codes)
            WMI_MAP.put("5XR", "Luyuan");
            // Lvt (1 codes)
            WMI_MAP.put("7L7", "Lvt");
            // Lynk & Co (3 codes)
            WMI_MAP.put("LT3", "Lynk & Co");
            WMI_MAP.put("LYC", "Lynk & Co");
            WMI_MAP.put("LYK", "Lynk & Co");
            // M & J Trailers Unlimited INC (1 codes)
            WMI_MAP.put("4MG", "M & J Trailers Unlimited INC");
            // M.b. Bowen Company LLC (1 codes)
            WMI_MAP.put("7VL", "M.b. Bowen Company LLC");
            // M.d. Products INC (1 codes)
            WMI_MAP.put("595", "M.d. Products INC");
            // M.h. Eby, INC (1 codes)
            WMI_MAP.put("4A2", "M.h. Eby, INC");
            // MAN (21 codes)
            WMI_MAP.put("LZM", "MAN");
            WMI_MAP.put("MAN", "MAN");
            WMI_MAP.put("WMA", "MAN");
            WMI_MAP.put("WMB", "MAN");
            WMI_MAP.put("WMC", "MAN");
            WMI_MAP.put("WMD", "MAN");
            WMI_MAP.put("WMH", "MAN");
            WMI_MAP.put("WMJ", "MAN");
            WMI_MAP.put("WMK", "MAN");
            WMI_MAP.put("WML", "MAN");
            WMI_MAP.put("WMM", "MAN");
            WMI_MAP.put("WMN", "MAN");
            WMI_MAP.put("WMP", "MAN");
            WMI_MAP.put("WMR", "MAN");
            WMI_MAP.put("WMS", "MAN");
            WMI_MAP.put("WMT", "MAN");
            WMI_MAP.put("WMU", "MAN");
            WMI_MAP.put("WMV", "MAN");
            WMI_MAP.put("WMY", "MAN");
            WMI_MAP.put("WMZ", "MAN");
            WMI_MAP.put("YLR", "MAN");
            // MBK (18 codes)
            WMI_MAP.put("VG5", "MBK");
            WMI_MAP.put("VGA", "MBK");
            WMI_MAP.put("VGB", "MBK");
            WMI_MAP.put("VGC", "MBK");
            WMI_MAP.put("VGJ", "MBK");
            WMI_MAP.put("VGK", "MBK");
            WMI_MAP.put("VGM", "MBK");
            WMI_MAP.put("VGN", "MBK");
            WMI_MAP.put("VGP", "MBK");
            WMI_MAP.put("VGR", "MBK");
            WMI_MAP.put("VGS", "MBK");
            WMI_MAP.put("VGT", "MBK");
            WMI_MAP.put("VGU", "MBK");
            WMI_MAP.put("VGV", "MBK");
            WMI_MAP.put("VGW", "MBK");
            WMI_MAP.put("VGX", "MBK");
            WMI_MAP.put("VGY", "MBK");
            WMI_MAP.put("VGZ", "MBK");
            // MG (3 codes)
            WMI_MAP.put("LSY", "MG");
            WMI_MAP.put("SRF", "MG");
            WMI_MAP.put("SRH", "MG");
            // MG Rover (1 codes)
            WMI_MAP.put("SAV", "MG Rover");
            // MV Agusta (1 codes)
            WMI_MAP.put("ZDZ", "MV Agusta");
            // MZ (1 codes)
            WMI_MAP.put("YCZ", "MZ");
            // Mac (1 codes)
            WMI_MAP.put("558", "Mac");
            // Mac Trailer Manufacturing (1 codes)
            WMI_MAP.put("5MA", "Mac Trailer Manufacturing");
            // Mac-Lander Incorporated (1 codes)
            WMI_MAP.put("4UV", "Mac-Lander Incorporated");
            // Mack (4 codes)
            WMI_MAP.put("3X1", "Mack");
            WMI_MAP.put("3X2", "Mack");
            WMI_MAP.put("6AC", "Mack");
            WMI_MAP.put("VG8", "Mack");
            // Madjax (1 codes)
            WMI_MAP.put("7WR", "Madjax");
            // Maeving (1 codes)
            WMI_MAP.put("SE4", "Maeving");
            // Magic Tilt Trailers (1 codes)
            WMI_MAP.put("1M5", "Magic Tilt Trailers");
            // Magnum (1 codes)
            WMI_MAP.put("4SL", "Magnum");
            // Magnum Products (1 codes)
            WMI_MAP.put("5AJ", "Magnum Products");
            // Magnum Trailers Of Austin (1 codes)
            WMI_MAP.put("1V5", "Magnum Trailers Of Austin");
            // Mahindra (4 codes)
            WMI_MAP.put("MA1", "Mahindra");
            WMI_MAP.put("MAX", "Mahindra");
            WMI_MAP.put("MBX", "Mahindra");
            WMI_MAP.put("MCV", "Mahindra");
            // Mahindra Trailer (1 codes)
            WMI_MAP.put("7LM", "Mahindra Trailer");
            // Maiche (1 codes)
            WMI_MAP.put("R6P", "Maiche");
            // Maico (1 codes)
            WMI_MAP.put("ZEJ", "Maico");
            // Majestic Corporation (1 codes)
            WMI_MAP.put("5VA", "Majestic Corporation");
            // Malaguti (2 codes)
            WMI_MAP.put("Z8M", "Malaguti");
            WMI_MAP.put("ZEM", "Malaguti");
            // Malibu Boats (1 codes)
            WMI_MAP.put("59X", "Malibu Boats");
            // Mana (1 codes)
            WMI_MAP.put("7GB", "Mana");
            // Manac Trailers USA (1 codes)
            WMI_MAP.put("5MC", "Manac Trailers USA");
            // Manley Trailers (1 codes)
            WMI_MAP.put("7J8", "Manley Trailers");
            // Manufacturas Industriales Gami, S.a.de C.v (1 codes)
            WMI_MAP.put("3A1", "Manufacturas Industriales Gami, S.a.de C.v");
            // Marauder Travelers Incorporated (1 codes)
            WMI_MAP.put("1M7", "Marauder Travelers Incorporated");
            // Marine Master Trailers (1 codes)
            WMI_MAP.put("5JU", "Marine Master Trailers");
            // Mark Line Industries Of Pennsylvania, Inc. (1 codes)
            WMI_MAP.put("4BP", "Mark Line Industries Of Pennsylvania, Inc.");
            // Mark's Trailers INC (1 codes)
            WMI_MAP.put("1YA", "Mark's Trailers INC");
            // Marlon Recreational Products Ltd. (1 codes)
            WMI_MAP.put("2MW", "Marlon Recreational Products Ltd.");
            // Marmon Motor Co (1 codes)
            WMI_MAP.put("1JU", "Marmon Motor Co");
            // Marshell (1 codes)
            WMI_MAP.put("L4M", "Marshell");
            // Martinez (1 codes)
            WMI_MAP.put("3A0", "Martinez");
            // Maruti (1 codes)
            WMI_MAP.put("MAR", "Maruti");
            // Maserati (34 codes)
            WMI_MAP.put("ZAM", "Maserati");
            WMI_MAP.put("ZAN", "Maserati");
            WMI_MAP.put("ZN1", "Maserati");
            WMI_MAP.put("ZN2", "Maserati");
            WMI_MAP.put("ZN3", "Maserati");
            WMI_MAP.put("ZN4", "Maserati");
            WMI_MAP.put("ZN5", "Maserati");
            WMI_MAP.put("ZN6", "Maserati");
            WMI_MAP.put("ZN7", "Maserati");
            WMI_MAP.put("ZN8", "Maserati");
            WMI_MAP.put("ZN9", "Maserati");
            WMI_MAP.put("ZNA", "Maserati");
            WMI_MAP.put("ZNB", "Maserati");
            WMI_MAP.put("ZNC", "Maserati");
            WMI_MAP.put("ZND", "Maserati");
            WMI_MAP.put("ZNE", "Maserati");
            WMI_MAP.put("ZNF", "Maserati");
            WMI_MAP.put("ZNG", "Maserati");
            WMI_MAP.put("ZNH", "Maserati");
            WMI_MAP.put("ZNJ", "Maserati");
            WMI_MAP.put("ZNK", "Maserati");
            WMI_MAP.put("ZNL", "Maserati");
            WMI_MAP.put("ZNM", "Maserati");
            WMI_MAP.put("ZNN", "Maserati");
            WMI_MAP.put("ZNP", "Maserati");
            WMI_MAP.put("ZNR", "Maserati");
            WMI_MAP.put("ZNS", "Maserati");
            WMI_MAP.put("ZNT", "Maserati");
            WMI_MAP.put("ZNU", "Maserati");
            WMI_MAP.put("ZNV", "Maserati");
            WMI_MAP.put("ZNW", "Maserati");
            WMI_MAP.put("ZNX", "Maserati");
            WMI_MAP.put("ZNY", "Maserati");
            WMI_MAP.put("ZNZ", "Maserati");
            // Massimo Motor Sports (2 codes)
            WMI_MAP.put("57G", "Massimo Motor Sports");
            WMI_MAP.put("A8M", "Massimo Motor Sports");
            // Master Tow (1 codes)
            WMI_MAP.put("4DF", "Master Tow");
            // Masterbuilt Manufacturing Inc. (1 codes)
            WMI_MAP.put("5LG", "Masterbuilt Manufacturing Inc.");
            // Mastercraft Boat Company (1 codes)
            WMI_MAP.put("19M", "Mastercraft Boat Company");
            // Mastercraft Tools Florida, Inc. Dba Altocraft USA (1 codes)
            WMI_MAP.put("560", "Mastercraft Tools Florida, Inc. Dba Altocraft USA");
            // Mastiff Trailers (1 codes)
            WMI_MAP.put("7P0", "Mastiff Trailers");
            // Mathews Mechanical Contractors INC (1 codes)
            WMI_MAP.put("49Y", "Mathews Mechanical Contractors INC");
            // Matra (1 codes)
            WMI_MAP.put("VF8", "Matra");
            // Max Built (1 codes)
            WMI_MAP.put("7K4", "Max Built");
            // Max-Atlas (1 codes)
            WMI_MAP.put("2VM", "Max-Atlas");
            // Maxey Welding (2 codes)
            WMI_MAP.put("55D", "Maxey Welding");
            WMI_MAP.put("5GX", "Maxey Welding");
            // Maxi Roule INC (1 codes)
            WMI_MAP.put("2MX", "Maxi Roule INC");
            // Maxxd Trailers Drop-N-Load (1 codes)
            WMI_MAP.put("5R8", "Maxxd Trailers Drop-N-Load");
            // Maxxim (1 codes)
            WMI_MAP.put("3FZ", "Maxxim");
            // Maybach (2 codes)
            WMI_MAP.put("SCD", "Maybach");
            WMI_MAP.put("WEB", "Maybach");
            // Mazda (27 codes)
            WMI_MAP.put("1Y1", "Mazda");
            WMI_MAP.put("1YV", "Mazda");
            WMI_MAP.put("3MD", "Mazda");
            WMI_MAP.put("3MV", "Mazda");
            WMI_MAP.put("3MY", "Mazda");
            WMI_MAP.put("3MZ", "Mazda");
            WMI_MAP.put("4F2", "Mazda");
            WMI_MAP.put("4F3", "Mazda");
            WMI_MAP.put("4F4", "Mazda");
            WMI_MAP.put("5YV", "Mazda");
            WMI_MAP.put("6MZ", "Mazda");
            WMI_MAP.put("JC1", "Mazda");
            WMI_MAP.put("JG1", "Mazda");
            WMI_MAP.put("JG7", "Mazda");
            WMI_MAP.put("JM1", "Mazda");
            WMI_MAP.put("JM2", "Mazda");
            WMI_MAP.put("JM3", "Mazda");
            WMI_MAP.put("JM6", "Mazda");
            WMI_MAP.put("JM7", "Mazda");
            WMI_MAP.put("JM8", "Mazda");
            WMI_MAP.put("JMZ", "Mazda");
            WMI_MAP.put("LP5", "Mazda");
            WMI_MAP.put("LVR", "Mazda");
            WMI_MAP.put("SYA", "Mazda");
            WMI_MAP.put("SYE", "Mazda");
            WMI_MAP.put("XTY", "Mazda");
            WMI_MAP.put("YCM", "Mazda");
            // Mbi (1 codes)
            WMI_MAP.put("ZB0", "Mbi");
            // Mc Moto (1 codes)
            WMI_MAP.put("ZZ3", "Mc Moto");
            // McLaren (1 codes)
            WMI_MAP.put("SBM", "McLaren");
            // Mcclain Trailers, INC (1 codes)
            WMI_MAP.put("4LY", "Mcclain Trailers, INC");
            // Mccullough (1 codes)
            WMI_MAP.put("166", "Mccullough");
            // Mccullough Trailer Corporation (1 codes)
            WMI_MAP.put("41B", "Mccullough Trailer Corporation");
            // Mccullugh Trailers (1 codes)
            WMI_MAP.put("11J", "Mccullugh Trailers");
            // Mckenzie (2 codes)
            WMI_MAP.put("4K0", "Mckenzie");
            WMI_MAP.put("51X", "Mckenzie");
            // Mclaughlin (1 codes)
            WMI_MAP.put("7HW", "Mclaughlin");
            // Mct (1 codes)
            WMI_MAP.put("7GC", "Mct");
            // Mct Industries, Inc. (1 codes)
            WMI_MAP.put("15C", "Mct Industries, Inc.");
            // Meb Trailer Sales (1 codes)
            WMI_MAP.put("492", "Meb Trailer Sales");
            // Mega (2 codes)
            WMI_MAP.put("R8G", "Mega");
            WMI_MAP.put("VGH", "Mega");
            // Meiduo (1 codes)
            WMI_MAP.put("LYD", "Meiduo");
            // Mercedes-Benz (63 codes)
            WMI_MAP.put("1MB", "Mercedes-Benz");
            WMI_MAP.put("4JG", "Mercedes-Benz");
            WMI_MAP.put("4JP", "Mercedes-Benz");
            WMI_MAP.put("55S", "Mercedes-Benz");
            WMI_MAP.put("8BN", "Mercedes-Benz");
            WMI_MAP.put("8BR", "Mercedes-Benz");
            WMI_MAP.put("8BT", "Mercedes-Benz");
            WMI_MAP.put("8BU", "Mercedes-Benz");
            WMI_MAP.put("9BM", "Mercedes-Benz");
            WMI_MAP.put("9DB", "Mercedes-Benz");
            WMI_MAP.put("MBR", "Mercedes-Benz");
            WMI_MAP.put("SDC", "Mercedes-Benz");
            WMI_MAP.put("VSA", "Mercedes-Benz");
            WMI_MAP.put("VUF", "Mercedes-Benz");
            WMI_MAP.put("VUM", "Mercedes-Benz");
            WMI_MAP.put("VUN", "Mercedes-Benz");
            WMI_MAP.put("W1A", "Mercedes-Benz");
            WMI_MAP.put("W1K", "Mercedes-Benz");
            WMI_MAP.put("W1L", "Mercedes-Benz");
            WMI_MAP.put("W1M", "Mercedes-Benz");
            WMI_MAP.put("W1N", "Mercedes-Benz");
            WMI_MAP.put("W1P", "Mercedes-Benz");
            WMI_MAP.put("W1R", "Mercedes-Benz");
            WMI_MAP.put("W1W", "Mercedes-Benz");
            WMI_MAP.put("W1X", "Mercedes-Benz");
            WMI_MAP.put("W1Y", "Mercedes-Benz");
            WMI_MAP.put("W1Z", "Mercedes-Benz");
            WMI_MAP.put("WD0", "Mercedes-Benz");
            WMI_MAP.put("WD1", "Mercedes-Benz");
            WMI_MAP.put("WD2", "Mercedes-Benz");
            WMI_MAP.put("WD3", "Mercedes-Benz");
            WMI_MAP.put("WD4", "Mercedes-Benz");
            WMI_MAP.put("WD5", "Mercedes-Benz");
            WMI_MAP.put("WD6", "Mercedes-Benz");
            WMI_MAP.put("WD7", "Mercedes-Benz");
            WMI_MAP.put("WD8", "Mercedes-Benz");
            WMI_MAP.put("WD9", "Mercedes-Benz");
            WMI_MAP.put("WDA", "Mercedes-Benz");
            WMI_MAP.put("WDB", "Mercedes-Benz");
            WMI_MAP.put("WDC", "Mercedes-Benz");
            WMI_MAP.put("WDD", "Mercedes-Benz");
            WMI_MAP.put("WDE", "Mercedes-Benz");
            WMI_MAP.put("WDF", "Mercedes-Benz");
            WMI_MAP.put("WDG", "Mercedes-Benz");
            WMI_MAP.put("WDH", "Mercedes-Benz");
            WMI_MAP.put("WDJ", "Mercedes-Benz");
            WMI_MAP.put("WDK", "Mercedes-Benz");
            WMI_MAP.put("WDL", "Mercedes-Benz");
            WMI_MAP.put("WDM", "Mercedes-Benz");
            WMI_MAP.put("WDN", "Mercedes-Benz");
            WMI_MAP.put("WDP", "Mercedes-Benz");
            WMI_MAP.put("WDR", "Mercedes-Benz");
            WMI_MAP.put("WDS", "Mercedes-Benz");
            WMI_MAP.put("WDT", "Mercedes-Benz");
            WMI_MAP.put("WDU", "Mercedes-Benz");
            WMI_MAP.put("WDV", "Mercedes-Benz");
            WMI_MAP.put("WDW", "Mercedes-Benz");
            WMI_MAP.put("WDX", "Mercedes-Benz");
            WMI_MAP.put("WDY", "Mercedes-Benz");
            WMI_MAP.put("WDZ", "Mercedes-Benz");
            WMI_MAP.put("WEA", "Mercedes-Benz");
            WMI_MAP.put("WMF", "Mercedes-Benz");
            WMI_MAP.put("WMX", "Mercedes-Benz");
            // Mercury (23 codes)
            WMI_MAP.put("1M1", "Mercury");
            WMI_MAP.put("1M2", "Mercury");
            WMI_MAP.put("1M3", "Mercury");
            WMI_MAP.put("1M4", "Mercury");
            WMI_MAP.put("1M8", "Mercury");
            WMI_MAP.put("1ME", "Mercury");
            WMI_MAP.put("1MH", "Mercury");
            WMI_MAP.put("1MR", "Mercury");
            WMI_MAP.put("1ZW", "Mercury");
            WMI_MAP.put("2M1", "Mercury");
            WMI_MAP.put("2M2", "Mercury");
            WMI_MAP.put("2M3", "Mercury");
            WMI_MAP.put("2M4", "Mercury");
            WMI_MAP.put("2M5", "Mercury");
            WMI_MAP.put("2M6", "Mercury");
            WMI_MAP.put("2ME", "Mercury");
            WMI_MAP.put("2MH", "Mercury");
            WMI_MAP.put("2MR", "Mercury");
            WMI_MAP.put("3MA", "Mercury");
            WMI_MAP.put("3ME", "Mercury");
            WMI_MAP.put("4M2", "Mercury");
            WMI_MAP.put("4M3", "Mercury");
            WMI_MAP.put("4M4", "Mercury");
            // Meridian Motors Company (1 codes)
            WMI_MAP.put("525", "Meridian Motors Company");
            // Merritt (1 codes)
            WMI_MAP.put("1MT", "Merritt");
            // Mertz Integration (1 codes)
            WMI_MAP.put("7Z6", "Mertz Integration");
            // Mertz Manufacturing (1 codes)
            WMI_MAP.put("7KF", "Mertz Manufacturing");
            // Metal Craft Manufacturing (1 codes)
            WMI_MAP.put("58L", "Metal Craft Manufacturing");
            // Metal Craft Trailers (1 codes)
            WMI_MAP.put("1FW", "Metal Craft Trailers");
            // Metalium Industries (1 codes)
            WMI_MAP.put("3NG", "Metalium Industries");
            // Metro Fab INC (1 codes)
            WMI_MAP.put("44Y", "Metro Fab INC");
            // Metrorider LLC (1 codes)
            WMI_MAP.put("5WN", "Metrorider LLC");
            // Metzger Machine & Engineering (1 codes)
            WMI_MAP.put("1M6", "Metzger Machine & Engineering");
            // Mev (1 codes)
            WMI_MAP.put("R1J", "Mev");
            // Meyers Manx (1 codes)
            WMI_MAP.put("7ZJ", "Meyers Manx");
            // Mgs Incorparated (1 codes)
            WMI_MAP.put("16M", "Mgs Incorparated");
            // Mickey Truck Bodies Inc. (1 codes)
            WMI_MAP.put("5CW", "Mickey Truck Bodies Inc.");
            // Micro-Lite Trailer (1 codes)
            WMI_MAP.put("5VD", "Micro-Lite Trailer");
            // Midsota Manufacturing (1 codes)
            WMI_MAP.put("57M", "Midsota Manufacturing");
            // Midwest Trailers (1 codes)
            WMI_MAP.put("5A5", "Midwest Trailers");
            // Midwest Trailers Of Sikeston, Inc. (1 codes)
            WMI_MAP.put("42N", "Midwest Trailers Of Sikeston, Inc.");
            // Mightymover Trailers INC (1 codes)
            WMI_MAP.put("4AG", "Mightymover Trailers INC");
            // Miles (1 codes)
            WMI_MAP.put("LEC", "Miles");
            // Milestone (1 codes)
            WMI_MAP.put("5RX", "Milestone");
            // Miller Built Trailers (1 codes)
            WMI_MAP.put("5K1", "Miller Built Trailers");
            // Miller Trailers Incorporated (1 codes)
            WMI_MAP.put("1ML", "Miller Trailers Incorporated");
            // Milwaukee Motorcycle Company (1 codes)
            WMI_MAP.put("5BB", "Milwaukee Motorcycle Company");
            // Mini (1 codes)
            WMI_MAP.put("WMW", "Mini");
            // Mirage Trailers (1 codes)
            WMI_MAP.put("5M3", "Mirage Trailers");
            // Miska Trailer Factory (1 codes)
            WMI_MAP.put("2MS", "Miska Trailer Factory");
            // Mitchell Industries INC (1 codes)
            WMI_MAP.put("12U", "Mitchell Industries INC");
            // Mitsubishi (30 codes)
            WMI_MAP.put("1Z2", "Mitsubishi");
            WMI_MAP.put("1Z3", "Mitsubishi");
            WMI_MAP.put("1Z4", "Mitsubishi");
            WMI_MAP.put("1Z6", "Mitsubishi");
            WMI_MAP.put("1Z7", "Mitsubishi");
            WMI_MAP.put("1Z8", "Mitsubishi");
            WMI_MAP.put("4A3", "Mitsubishi");
            WMI_MAP.put("4A4", "Mitsubishi");
            WMI_MAP.put("4A5", "Mitsubishi");
            WMI_MAP.put("4B3", "Mitsubishi");
            WMI_MAP.put("6F5", "Mitsubishi");
            WMI_MAP.put("6MM", "Mitsubishi");
            WMI_MAP.put("6MP", "Mitsubishi");
            WMI_MAP.put("93X", "Mitsubishi");
            WMI_MAP.put("JA3", "Mitsubishi");
            WMI_MAP.put("JA4", "Mitsubishi");
            WMI_MAP.put("JA7", "Mitsubishi");
            WMI_MAP.put("JJ3", "Mitsubishi");
            WMI_MAP.put("JL5", "Mitsubishi");
            WMI_MAP.put("JL6", "Mitsubishi");
            WMI_MAP.put("JL7", "Mitsubishi");
            WMI_MAP.put("JMB", "Mitsubishi");
            WMI_MAP.put("JMY", "Mitsubishi");
            WMI_MAP.put("KPH", "Mitsubishi");
            WMI_MAP.put("MA7", "Mitsubishi");
            WMI_MAP.put("MCM", "Mitsubishi");
            WMI_MAP.put("ML3", "Mitsubishi");
            WMI_MAP.put("X7M", "Mitsubishi");
            WMI_MAP.put("XMC", "Mitsubishi");
            WMI_MAP.put("XUN", "Mitsubishi");
            // Mitsubishi Fuso (3 codes)
            WMI_MAP.put("JW6", "Mitsubishi Fuso");
            WMI_MAP.put("JW7", "Mitsubishi Fuso");
            WMI_MAP.put("TYB", "Mitsubishi Fuso");
            // Mizer Motor Works (1 codes)
            WMI_MAP.put("511", "Mizer Motor Works");
            // Mjm (1 codes)
            WMI_MAP.put("7VM", "Mjm");
            // Mjt Manufacturing (1 codes)
            WMI_MAP.put("4GK", "Mjt Manufacturing");
            // Mking (1 codes)
            WMI_MAP.put("R74", "Mking");
            // Mm Spirit, Inc. Dba American Spirit (1 codes)
            WMI_MAP.put("5MH", "Mm Spirit, Inc. Dba American Spirit");
            // Mmdi, Inc. Dba Metro Metal & Design, Inc. & Metro Dominator (1 codes)
            WMI_MAP.put("563", "Mmdi, Inc. Dba Metro Metal & Design, Inc. & Metro Dominator");
            // Mo Trailers Corp. (1 codes)
            WMI_MAP.put("101", "Mo Trailers Corp.");
            // Mobile Suites (1 codes)
            WMI_MAP.put("5KE", "Mobile Suites");
            // Mobile Traveler, Inc. (1 codes)
            WMI_MAP.put("40M", "Mobile Traveler, Inc.");
            // Model G (1 codes)
            WMI_MAP.put("7T0", "Model G");
            // Modern Buggy (1 codes)
            WMI_MAP.put("72W", "Modern Buggy");
            // Moffett Utility Trailers (1 codes)
            WMI_MAP.put("5L7", "Moffett Utility Trailers");
            // Moke (3 codes)
            WMI_MAP.put("5YN", "Moke");
            WMI_MAP.put("7TU", "Moke");
            WMI_MAP.put("SD8", "Moke");
            // Monaco (1 codes)
            WMI_MAP.put("51T", "Monaco");
            // Monaco RV (1 codes)
            WMI_MAP.put("51Z", "Monaco RV");
            // Monarch-Mclaren (1 codes)
            WMI_MAP.put("43M", "Monarch-Mclaren");
            // Monon (1 codes)
            WMI_MAP.put("1NN", "Monon");
            // Monroe Towmaster (1 codes)
            WMI_MAP.put("4KN", "Monroe Towmaster");
            // Moody (1 codes)
            WMI_MAP.put("1MM", "Moody");
            // Moran Welding (1 codes)
            WMI_MAP.put("7K7", "Moran Welding");
            // Morbark (1 codes)
            WMI_MAP.put("4S8", "Morbark");
            // Morgan (1 codes)
            WMI_MAP.put("SA9", "Morgan");
            // Moritz Inc. (1 codes)
            WMI_MAP.put("49M", "Moritz Inc.");
            // Moritz International (1 codes)
            WMI_MAP.put("4WX", "Moritz International");
            // Morris (1 codes)
            WMI_MAP.put("SAW", "Morris");
            // Morris Farms (1 codes)
            WMI_MAP.put("4VR", "Morris Farms");
            // Moskvich (1 codes)
            WMI_MAP.put("XVL", "Moskvich");
            // Mota (1 codes)
            WMI_MAP.put("7WZ", "Mota");
            // Moto (1 codes)
            WMI_MAP.put("7N6", "Moto");
            // Moto Guzzi (5 codes)
            WMI_MAP.put("ZDN", "Moto Guzzi");
            WMI_MAP.put("ZEG", "Moto Guzzi");
            WMI_MAP.put("ZEN", "Moto Guzzi");
            WMI_MAP.put("ZGG", "Moto Guzzi");
            WMI_MAP.put("ZGU", "Moto Guzzi");
            // Moto Morini (2 codes)
            WMI_MAP.put("HL4", "Moto Morini");
            WMI_MAP.put("ZDP", "Moto Morini");
            // Motoadvent (1 codes)
            WMI_MAP.put("5ZR", "Motoadvent");
            // Motomarina (1 codes)
            WMI_MAP.put("ZB2", "Motomarina");
            // Motor Coach Industries (3 codes)
            WMI_MAP.put("2MG", "Motor Coach Industries");
            WMI_MAP.put("2TU", "Motor Coach Industries");
            WMI_MAP.put("3BM", "Motor Coach Industries");
            // Movitron S.r.l. (1 codes)
            WMI_MAP.put("ZHK", "Movitron S.r.l.");
            // Mq Power (3 codes)
            WMI_MAP.put("3AU", "Mq Power");
    }

    private static void initWMI7() {
            WMI_MAP.put("4GN", "Mq Power");
            WMI_MAP.put("5SL", "Mq Power");
            // Mrv (1 codes)
            WMI_MAP.put("1MW", "Mrv");
            // Mti (1 codes)
            WMI_MAP.put("56V", "Mti");
            // Mullen Automotive Inc. (2 codes)
            WMI_MAP.put("7TZ", "Mullen Automotive Inc.");
            WMI_MAP.put("7VU", "Mullen Automotive Inc.");
            // Mustang Trailer A/S (1 codes)
            WMI_MAP.put("UH6", "Mustang Trailer A/S");
            // Muz Of North America (1 codes)
            WMI_MAP.put("SNZ", "Muz Of North America");
            // Mvm7, LLC (1 codes)
            WMI_MAP.put("7GY", "Mvm7, LLC");
            // Mvp RV Inc. (thor California) (1 codes)
            WMI_MAP.put("4XT", "Mvp RV Inc. (thor California)");
            // Mycar (1 codes)
            WMI_MAP.put("XZ1", "Mycar");
            // Myco Trailers (1 codes)
            WMI_MAP.put("4JF", "Myco Trailers");
            // N & N Remorque INC (1 codes)
            WMI_MAP.put("2NE", "N & N Remorque INC");
            // Nabors Trailers Of America (1 codes)
            WMI_MAP.put("5BA", "Nabors Trailers Of America");
            // Nabors Trailers, Inc. (1 codes)
            WMI_MAP.put("1NT", "Nabors Trailers, Inc.");
            // Nanchang Freedom Technology Limited Company (1 codes)
            WMI_MAP.put("L0E", "Nanchang Freedom Technology Limited Company");
            // Nanfang Space Navigation Science & Technology (1 codes)
            WMI_MAP.put("LAY", "Nanfang Space Navigation Science & Technology");
            // Nash (1 codes)
            WMI_MAP.put("4N1", "Nash");
            // National Manufacturing Company (1 codes)
            WMI_MAP.put("4BE", "National Manufacturing Company");
            // National Signal (1 codes)
            WMI_MAP.put("7SS", "National Signal");
            // National Trailer Manufacturing (1 codes)
            WMI_MAP.put("7UG", "National Trailer Manufacturing");
            // Nationcraft (1 codes)
            WMI_MAP.put("7PV", "Nationcraft");
            // Nations Trailers INC (1 codes)
            WMI_MAP.put("4XX", "Nations Trailers INC");
            // Native Trailers (1 codes)
            WMI_MAP.put("7ZM", "Native Trailers");
            // Naxeon (1 codes)
            WMI_MAP.put("HG6", "Naxeon");
            // Nea (1 codes)
            WMI_MAP.put("N51", "Nea");
            // Neal Manufacturing (1 codes)
            WMI_MAP.put("4A0", "Neal Manufacturing");
            // Neighborhood Electric Vehicle (1 codes)
            WMI_MAP.put("4ZL", "Neighborhood Electric Vehicle");
            // Neo Manufacturing (1 codes)
            WMI_MAP.put("54B", "Neo Manufacturing");
            // Neoplan (1 codes)
            WMI_MAP.put("WKA", "Neoplan");
            // New Flyer (2 codes)
            WMI_MAP.put("2FY", "New Flyer");
            WMI_MAP.put("5FY", "New Flyer");
            // Newbot (1 codes)
            WMI_MAP.put("R6J", "Newbot");
            // Newman's Manufacturing Incorporated (1 codes)
            WMI_MAP.put("5A8", "Newman's Manufacturing Incorporated");
            // Newmar Corporation (1 codes)
            WMI_MAP.put("5NC", "Newmar Corporation");
            // Nexhaul Trailers (1 codes)
            WMI_MAP.put("564", "Nexhaul Trailers");
            // Nicot (1 codes)
            WMI_MAP.put("H2H", "Nicot");
            // Niftylift (1 codes)
            WMI_MAP.put("SLN", "Niftylift");
            // Nikota USA (1 codes)
            WMI_MAP.put("L4B", "Nikota USA");
            // Ningbo Dalong Smooth Locomotive Industry Co., Ltd. (1 codes)
            WMI_MAP.put("L4Y", "Ningbo Dalong Smooth Locomotive Industry Co., Ltd.");
            // Ningbo Kangda Bicycle Co., Ltd. (1 codes)
            WMI_MAP.put("L5M", "Ningbo Kangda Bicycle Co., Ltd.");
            // Ningbo Motorcycle Factory (1 codes)
            WMI_MAP.put("L3Y", "Ningbo Motorcycle Factory");
            // Nio (1 codes)
            WMI_MAP.put("LZW", "Nio");
            // Nissan (116 codes)
            WMI_MAP.put("1N4", "Nissan");
            WMI_MAP.put("1N6", "Nissan");
            WMI_MAP.put("1N8", "Nissan");
            WMI_MAP.put("1N9", "Nissan");
            WMI_MAP.put("1NP", "Nissan");
            WMI_MAP.put("2NV", "Nissan");
            WMI_MAP.put("3N1", "Nissan");
            WMI_MAP.put("3N6", "Nissan");
            WMI_MAP.put("3N8", "Nissan");
            WMI_MAP.put("3NV", "Nissan");
            WMI_MAP.put("3PC", "Nissan");
            WMI_MAP.put("4N2", "Nissan");
            WMI_MAP.put("4N3", "Nissan");
            WMI_MAP.put("4N4", "Nissan");
            WMI_MAP.put("5BZ", "Nissan");
            WMI_MAP.put("5N1", "Nissan");
            WMI_MAP.put("6F4", "Nissan");
            WMI_MAP.put("94D", "Nissan");
            WMI_MAP.put("JN1", "Nissan");
            WMI_MAP.put("JN3", "Nissan");
            WMI_MAP.put("JN4", "Nissan");
            WMI_MAP.put("JN6", "Nissan");
            WMI_MAP.put("JN8", "Nissan");
            WMI_MAP.put("JNA", "Nissan");
            WMI_MAP.put("JNB", "Nissan");
            WMI_MAP.put("JNC", "Nissan");
            WMI_MAP.put("JND", "Nissan");
            WMI_MAP.put("JNE", "Nissan");
            WMI_MAP.put("JNF", "Nissan");
            WMI_MAP.put("JNT", "Nissan");
            WMI_MAP.put("JNV", "Nissan");
            WMI_MAP.put("JNZ", "Nissan");
            WMI_MAP.put("LDN", "Nissan");
            WMI_MAP.put("LDP", "Nissan");
            WMI_MAP.put("LDT", "Nissan");
            WMI_MAP.put("LDV", "Nissan");
            WMI_MAP.put("LGB", "Nissan");
            WMI_MAP.put("LN8", "Nissan");
            WMI_MAP.put("LNA", "Nissan");
            WMI_MAP.put("LNB", "Nissan");
            WMI_MAP.put("LNC", "Nissan");
            WMI_MAP.put("LND", "Nissan");
            WMI_MAP.put("LNE", "Nissan");
            WMI_MAP.put("LNF", "Nissan");
            WMI_MAP.put("LNG", "Nissan");
            WMI_MAP.put("LNH", "Nissan");
            WMI_MAP.put("LNJ", "Nissan");
            WMI_MAP.put("LNK", "Nissan");
            WMI_MAP.put("LNL", "Nissan");
            WMI_MAP.put("LNM", "Nissan");
            WMI_MAP.put("LNN", "Nissan");
            WMI_MAP.put("LNP", "Nissan");
            WMI_MAP.put("LNR", "Nissan");
            WMI_MAP.put("LNS", "Nissan");
            WMI_MAP.put("LNT", "Nissan");
            WMI_MAP.put("LNU", "Nissan");
            WMI_MAP.put("LNV", "Nissan");
            WMI_MAP.put("LNW", "Nissan");
            WMI_MAP.put("LNX", "Nissan");
            WMI_MAP.put("LNY", "Nissan");
            WMI_MAP.put("LNZ", "Nissan");
            WMI_MAP.put("MCD", "Nissan");
            WMI_MAP.put("MCG", "Nissan");
            WMI_MAP.put("SD2", "Nissan");
            WMI_MAP.put("SJD", "Nissan");
            WMI_MAP.put("SJN", "Nissan");
            WMI_MAP.put("SN1", "Nissan");
            WMI_MAP.put("SN3", "Nissan");
            WMI_MAP.put("SN4", "Nissan");
            WMI_MAP.put("SN6", "Nissan");
            WMI_MAP.put("SN8", "Nissan");
            WMI_MAP.put("SNC", "Nissan");
            WMI_MAP.put("SUN", "Nissan");
            WMI_MAP.put("VLG", "Nissan");
            WMI_MAP.put("VN1", "Nissan");
            WMI_MAP.put("VN2", "Nissan");
            WMI_MAP.put("VN3", "Nissan");
            WMI_MAP.put("VN4", "Nissan");
            WMI_MAP.put("VN5", "Nissan");
            WMI_MAP.put("VN6", "Nissan");
            WMI_MAP.put("VN7", "Nissan");
            WMI_MAP.put("VN8", "Nissan");
            WMI_MAP.put("VN9", "Nissan");
            WMI_MAP.put("VNA", "Nissan");
            WMI_MAP.put("VNB", "Nissan");
            WMI_MAP.put("VNC", "Nissan");
            WMI_MAP.put("VND", "Nissan");
            WMI_MAP.put("VNF", "Nissan");
            WMI_MAP.put("VNG", "Nissan");
            WMI_MAP.put("VNH", "Nissan");
            WMI_MAP.put("VNJ", "Nissan");
            WMI_MAP.put("VNL", "Nissan");
            WMI_MAP.put("VNM", "Nissan");
            WMI_MAP.put("VNN", "Nissan");
            WMI_MAP.put("VNP", "Nissan");
            WMI_MAP.put("VNR", "Nissan");
            WMI_MAP.put("VNS", "Nissan");
            WMI_MAP.put("VNT", "Nissan");
            WMI_MAP.put("VNU", "Nissan");
            WMI_MAP.put("VNV", "Nissan");
            WMI_MAP.put("VNW", "Nissan");
            WMI_MAP.put("VNX", "Nissan");
            WMI_MAP.put("VNY", "Nissan");
            WMI_MAP.put("VNZ", "Nissan");
            WMI_MAP.put("VS7", "Nissan");
            WMI_MAP.put("VSG", "Nissan");
            WMI_MAP.put("VSH", "Nissan");
            WMI_MAP.put("VSJ", "Nissan");
            WMI_MAP.put("VSK", "Nissan");
            WMI_MAP.put("VST", "Nissan");
            WMI_MAP.put("VSW", "Nissan");
            WMI_MAP.put("VTV", "Nissan");
            WMI_MAP.put("VTX", "Nissan");
            WMI_MAP.put("XD3", "Nissan");
            WMI_MAP.put("XMN", "Nissan");
            WMI_MAP.put("XWV", "Nissan");
            // Nito Bikes (1 codes)
            WMI_MAP.put("ZPR", "Nito Bikes");
            // Niu (3 codes)
            WMI_MAP.put("712", "Niu");
            WMI_MAP.put("HA6", "Niu");
            WMI_MAP.put("R1N", "Niu");
            // Nolan (1 codes)
            WMI_MAP.put("7U4", "Nolan");
            // Nomad Trailers (2 codes)
            WMI_MAP.put("52L", "Nomad Trailers");
            WMI_MAP.put("7K2", "Nomad Trailers");
            // Nordtek Trailers INC (1 codes)
            WMI_MAP.put("2ND", "Nordtek Trailers INC");
            // Norman Power Systems (1 codes)
            WMI_MAP.put("5WV", "Norman Power Systems");
            // Norstar Trailers (1 codes)
            WMI_MAP.put("50H", "Norstar Trailers");
            // Norstar Trailers Mexico S De Rl De Cv (1 codes)
            WMI_MAP.put("3EU", "Norstar Trailers Mexico S De Rl De Cv");
            // Nortex Trailers (1 codes)
            WMI_MAP.put("7L6", "Nortex Trailers");
            // North American Cargo (1 codes)
            WMI_MAP.put("5SM", "North American Cargo");
            // North Shore Manufacturing Company INC (1 codes)
            WMI_MAP.put("545", "North Shore Manufacturing Company INC");
            // Northwest Technologies INC (1 codes)
            WMI_MAP.put("55T", "Northwest Technologies INC");
            // Norton (1 codes)
            WMI_MAP.put("SH2", "Norton");
            // Norton Motorcycles (1 codes)
            WMI_MAP.put("SAY", "Norton Motorcycles");
            // Nortrail (1 codes)
            WMI_MAP.put("1DP", "Nortrail");
            // Nova Logix (1 codes)
            WMI_MAP.put("7WX", "Nova Logix");
            // Nst Motorcycles (1 codes)
            WMI_MAP.put("5V0", "Nst Motorcycles");
            // Nu Wa Industries, Inc. (1 codes)
            WMI_MAP.put("1NW", "Nu Wa Industries, Inc.");
            // Nuenergy (1 codes)
            WMI_MAP.put("7Y3", "Nuenergy");
            // Nwt Holdings, LLC (1 codes)
            WMI_MAP.put("7HY", "Nwt Holdings, LLC");
            // O'neal Trailers (1 codes)
            WMI_MAP.put("7G3", "O'neal Trailers");
            // Oak Creek Homes (1 codes)
            WMI_MAP.put("5TA", "Oak Creek Homes");
            // Oasis Trailer Manufacturing LTD (1 codes)
            WMI_MAP.put("2SL", "Oasis Trailer Manufacturing LTD");
            // Oem Fabricators, Inc. (1 codes)
            WMI_MAP.put("5J4", "Oem Fabricators, Inc.");
            // Offcool (1 codes)
            WMI_MAP.put("R68", "Offcool");
            // Offroad Campers LLC (1 codes)
            WMI_MAP.put("7W1", "Offroad Campers LLC");
            // Ohio Steel Trailers (1 codes)
            WMI_MAP.put("55C", "Ohio Steel Trailers");
            // Oka (1 codes)
            WMI_MAP.put("X8H", "Oka");
            // Old School Trailers LLC (1 codes)
            WMI_MAP.put("7LA", "Old School Trailers LLC");
            // Oldsmobile (5 codes)
            WMI_MAP.put("1G3", "Oldsmobile");
            WMI_MAP.put("1GH", "Oldsmobile");
            WMI_MAP.put("2G3", "Oldsmobile");
            WMI_MAP.put("3G3", "Oldsmobile");
            WMI_MAP.put("4NS", "Oldsmobile");
            // Omc Fishing Boat Group, Inc. (1 codes)
            WMI_MAP.put("5A6", "Omc Fishing Boat Group, Inc.");
            // Omega RV (1 codes)
            WMI_MAP.put("59H", "Omega RV");
            // Omni (1 codes)
            WMI_MAP.put("10Z", "Omni");
            // Onyx Motorcycles (1 codes)
            WMI_MAP.put("7ME", "Onyx Motorcycles");
            // Opel (15 codes)
            WMI_MAP.put("1G0", "Opel");
            WMI_MAP.put("LZ0", "Opel");
            WMI_MAP.put("LZA", "Opel");
            WMI_MAP.put("LZB", "Opel");
            WMI_MAP.put("LZC", "Opel");
            WMI_MAP.put("VSN", "Opel");
            WMI_MAP.put("VSX", "Opel");
            WMI_MAP.put("W08", "Opel");
            WMI_MAP.put("W0L", "Opel");
            WMI_MAP.put("W0P", "Opel");
            WMI_MAP.put("W0V", "Opel");
            WMI_MAP.put("W0X", "Opel");
            WMI_MAP.put("X8Z", "Opel");
            WMI_MAP.put("XWF", "Opel");
            WMI_MAP.put("XZU", "Opel");
            // Open Range RV Company (1 codes)
            WMI_MAP.put("5XM", "Open Range RV Company");
            // Operbus S.a De C.v. (2 codes)
            WMI_MAP.put("3PB", "Operbus S.a De C.v.");
            WMI_MAP.put("3PE", "Operbus S.a De C.v.");
            // Opm Specialties (1 codes)
            WMI_MAP.put("57N", "Opm Specialties");
            // Optare (1 codes)
            WMI_MAP.put("SAB", "Optare");
            // Optraffic (1 codes)
            WMI_MAP.put("H0N", "Optraffic");
            // Orange X (1 codes)
            WMI_MAP.put("3HU", "Orange X");
            // Orangeline (1 codes)
            WMI_MAP.put("7RD", "Orangeline");
            // Oreion Motors (2 codes)
            WMI_MAP.put("57R", "Oreion Motors");
            WMI_MAP.put("7UD", "Oreion Motors");
            // Oriental Shimao (1 codes)
            WMI_MAP.put("R76", "Oriental Shimao");
            // Orion Bus (2 codes)
            WMI_MAP.put("1VH", "Orion Bus");
            WMI_MAP.put("2BA", "Orion Bus");
            // Oshkosh (4 codes)
            WMI_MAP.put("10T", "Oshkosh");
            WMI_MAP.put("4CD", "Oshkosh");
            WMI_MAP.put("4ML", "Oshkosh");
            WMI_MAP.put("4P1", "Oshkosh");
            // Otokar (3 codes)
            WMI_MAP.put("VS0", "Otokar");
            WMI_MAP.put("VS1", "Otokar");
            WMI_MAP.put("VS2", "Otokar");
            // Outback (1 codes)
            WMI_MAP.put("4YD", "Outback");
            // Outdoors RV (1 codes)
            WMI_MAP.put("51W", "Outdoors RV");
            // Outlaw Trailers Sales (1 codes)
            WMI_MAP.put("7V8", "Outlaw Trailers Sales");
            // Owens Classic (1 codes)
            WMI_MAP.put("10W", "Owens Classic");
            // Owosso (1 codes)
            WMI_MAP.put("17J", "Owosso");
            // Ozark Trailer Sales (1 codes)
            WMI_MAP.put("7TX", "Ozark Trailer Sales");
            // P&t (1 codes)
            WMI_MAP.put("5JT", "P&t");
            // PAZ (1 codes)
            WMI_MAP.put("X1M", "PAZ");
            // Pa International (1 codes)
            WMI_MAP.put("4ZH", "Pa International");
            // Pace American (7 codes)
            WMI_MAP.put("40L", "Pace American");
            WMI_MAP.put("47Z", "Pace American");
            WMI_MAP.put("4FP", "Pace American");
            WMI_MAP.put("4P2", "Pace American");
            WMI_MAP.put("53P", "Pace American");
            WMI_MAP.put("5MV", "Pace American");
            WMI_MAP.put("5VZ", "Pace American");
            // Pacific Coachworks (1 codes)
            WMI_MAP.put("5UY", "Pacific Coachworks");
            // Pacific Trailers (1 codes)
            WMI_MAP.put("40R", "Pacific Trailers");
            // Pack Mule (1 codes)
            WMI_MAP.put("71E", "Pack Mule");
            // Pagsta (1 codes)
            WMI_MAP.put("57E", "Pagsta");
            // Paidm (1 codes)
            WMI_MAP.put("HA0", "Paidm");
            // Paiute Trailers (1 codes)
            WMI_MAP.put("5SB", "Paiute Trailers");
            // Paladin Motors (1 codes)
            WMI_MAP.put("7WH", "Paladin Motors");
            // Panus (1 codes)
            WMI_MAP.put("MP7", "Panus");
            // Paris (1 codes)
            WMI_MAP.put("154", "Paris");
            // Park (1 codes)
            WMI_MAP.put("13Z", "Park");
            // Parkwood Homes, Inc. (1 codes)
            WMI_MAP.put("475", "Parkwood Homes, Inc.");
            // Partner (1 codes)
            WMI_MAP.put("7VE", "Partner");
            // Patent Products, INC (1 codes)
            WMI_MAP.put("12Z", "Patent Products, INC");
            // Patriot (3 codes)
            WMI_MAP.put("4YM", "Patriot");
            WMI_MAP.put("7HA", "Patriot");
            WMI_MAP.put("7NG", "Patriot");
            // Patriot Campers (1 codes)
            WMI_MAP.put("6PM", "Patriot Campers");
            // Patriot Trailer Sales (1 codes)
            WMI_MAP.put("4MH", "Patriot Trailer Sales");
            // Pave (1 codes)
            WMI_MAP.put("7R2", "Pave");
            // Payload Trailers (1 codes)
            WMI_MAP.put("7S1", "Payload Trailers");
            // Pbm (1 codes)
            WMI_MAP.put("4PB", "Pbm");
            // Pci Manufacturing (2 codes)
            WMI_MAP.put("56C", "Pci Manufacturing");
            WMI_MAP.put("7FJ", "Pci Manufacturing");
            // Peach Cargo (1 codes)
            WMI_MAP.put("7FR", "Peach Cargo");
            // Peak Manufacturing Inc. (1 codes)
            WMI_MAP.put("2PE", "Peak Manufacturing Inc.");
            // Pebble Flow (1 codes)
            WMI_MAP.put("7YZ", "Pebble Flow");
            // Peerless (1 codes)
            WMI_MAP.put("1PL", "Peerless");
            // Peraves Ag (1 codes)
            WMI_MAP.put("TCP", "Peraves Ag");
            // Performance Trailer Inc. (1 codes)
            WMI_MAP.put("4HP", "Performance Trailer Inc.");
            // Pero Trailer Mfg. (1 codes)
            WMI_MAP.put("4PT", "Pero Trailer Mfg.");
            // Perry's Manufacturing Company (1 codes)
            WMI_MAP.put("46P", "Perry's Manufacturing Company");
            // Peterbilt (5 codes)
            WMI_MAP.put("1XP", "Peterbilt");
            WMI_MAP.put("2NP", "Peterbilt");
            WMI_MAP.put("2XP", "Peterbilt");
            WMI_MAP.put("3BP", "Peterbilt");
            WMI_MAP.put("3WP", "Peterbilt");
            // Peugeot (13 codes)
            WMI_MAP.put("936", "Peugeot");
            WMI_MAP.put("LP3", "Peugeot");
            WMI_MAP.put("SBB", "Peugeot");
            WMI_MAP.put("VF3", "Peugeot");
            WMI_MAP.put("VF4", "Peugeot");
            WMI_MAP.put("VFD", "Peugeot");
            WMI_MAP.put("VFF", "Peugeot");
            WMI_MAP.put("VFH", "Peugeot");
            WMI_MAP.put("VFP", "Peugeot");
            WMI_MAP.put("VLF", "Peugeot");
            WMI_MAP.put("VSB", "Peugeot");
            WMI_MAP.put("X8E", "Peugeot");
            WMI_MAP.put("ZEP", "Peugeot");
            // Phoenix Building Solutions (1 codes)
            WMI_MAP.put("7V2", "Phoenix Building Solutions");
            // Phoenix Trailers LLC (1 codes)
            WMI_MAP.put("5VW", "Phoenix Trailers LLC");
            // Piaggio (12 codes)
            WMI_MAP.put("MEE", "Piaggio");
            WMI_MAP.put("ZEE", "Piaggio");
            WMI_MAP.put("ZHN", "Piaggio");
            WMI_MAP.put("ZHP", "Piaggio");
            WMI_MAP.put("ZHR", "Piaggio");
            WMI_MAP.put("ZHS", "Piaggio");
            WMI_MAP.put("ZHT", "Piaggio");
            WMI_MAP.put("ZJM", "Piaggio");
            WMI_MAP.put("ZJP", "Piaggio");
            WMI_MAP.put("ZJR", "Piaggio");
            WMI_MAP.put("ZJS", "Piaggio");
            WMI_MAP.put("ZJT", "Piaggio");
            // Pickman (1 codes)
            WMI_MAP.put("R35", "Pickman");
            // Pilotcar (1 codes)
            WMI_MAP.put("NRY", "Pilotcar");
            // Pines (1 codes)
            WMI_MAP.put("1PN", "Pines");
            // Pines Trailers (1 codes)
            WMI_MAP.put("7SF", "Pines Trailers");
            // Pinnacle Manufacturing (1 codes)
            WMI_MAP.put("56B", "Pinnacle Manufacturing");
            // Pitts Trailers (1 codes)
            WMI_MAP.put("5JY", "Pitts Trailers");
            // Pj (1 codes)
            WMI_MAP.put("4P5", "Pj");
            // Pj Trailers Company, S.a. De C.v. (1 codes)
            WMI_MAP.put("3CV", "Pj Trailers Company, S.a. De C.v.");
            // Platinum Manufacturing LLC (1 codes)
            WMI_MAP.put("5HM", "Platinum Manufacturing LLC");
            // Platinumstar (1 codes)
            WMI_MAP.put("7XA", "Platinumstar");
            // Playbuoy Pontoon Mfg. INC (1 codes)
            WMI_MAP.put("4PM", "Playbuoy Pontoon Mfg. INC");
            // Pleasant Valley Teardrop Trailers (1 codes)
            WMI_MAP.put("57H", "Pleasant Valley Teardrop Trailers");
            // Pleasant View Mfg (1 codes)
            WMI_MAP.put("11P", "Pleasant View Mfg");
            // Plymouth (24 codes)
            WMI_MAP.put("1P3", "Plymouth");
            WMI_MAP.put("1P4", "Plymouth");
            WMI_MAP.put("1P5", "Plymouth");
            WMI_MAP.put("1P6", "Plymouth");
            WMI_MAP.put("1P7", "Plymouth");
            WMI_MAP.put("1P8", "Plymouth");
            WMI_MAP.put("1P9", "Plymouth");
            WMI_MAP.put("2P3", "Plymouth");
            WMI_MAP.put("2P4", "Plymouth");
            WMI_MAP.put("2P5", "Plymouth");
            WMI_MAP.put("2P6", "Plymouth");
            WMI_MAP.put("2P7", "Plymouth");
            WMI_MAP.put("2P8", "Plymouth");
            WMI_MAP.put("2P9", "Plymouth");
            WMI_MAP.put("3P3", "Plymouth");
            WMI_MAP.put("3P4", "Plymouth");
            WMI_MAP.put("3P5", "Plymouth");
            WMI_MAP.put("3P6", "Plymouth");
            WMI_MAP.put("3P7", "Plymouth");
            WMI_MAP.put("4P3", "Plymouth");
            WMI_MAP.put("JP3", "Plymouth");
            WMI_MAP.put("JP4", "Plymouth");
            WMI_MAP.put("JP7", "Plymouth");
            WMI_MAP.put("MP3", "Plymouth");
            // Polar Tank Trailer (2 codes)
            WMI_MAP.put("1PM", "Polar Tank Trailer");
            WMI_MAP.put("3H6", "Polar Tank Trailer");
            // Polaris (7 codes)
            WMI_MAP.put("3NE", "Polaris");
            WMI_MAP.put("3NS", "Polaris");
            WMI_MAP.put("4XA", "Polaris");
            WMI_MAP.put("52C", "Polaris");
            WMI_MAP.put("5VP", "Polaris");
            WMI_MAP.put("S21", "Polaris");
            WMI_MAP.put("TAP", "Polaris");
            // Polestar (2 codes)
            WMI_MAP.put("7SY", "Polestar");
            WMI_MAP.put("LPS", "Polestar");
            // Polyjohn Trailer (1 codes)
            WMI_MAP.put("4GJ", "Polyjohn Trailer");
            // Ponderosa Trailers (1 codes)
            WMI_MAP.put("4D4", "Ponderosa Trailers");
            // Pontiac (15 codes)
            WMI_MAP.put("1G2", "Pontiac");
            WMI_MAP.put("1G7", "Pontiac");
            WMI_MAP.put("1GM", "Pontiac");
            WMI_MAP.put("2C2", "Pontiac");
            WMI_MAP.put("2CG", "Pontiac");
            WMI_MAP.put("2G2", "Pontiac");
            WMI_MAP.put("2G7", "Pontiac");
            WMI_MAP.put("3G2", "Pontiac");
            WMI_MAP.put("3GM", "Pontiac");
            WMI_MAP.put("4G2", "Pontiac");
            WMI_MAP.put("5Y2", "Pontiac");
            WMI_MAP.put("6G2", "Pontiac");
            WMI_MAP.put("JG2", "Pontiac");
            WMI_MAP.put("JPT", "Pontiac");
            WMI_MAP.put("KL2", "Pontiac");
            // Pool Trailer Design (1 codes)
            WMI_MAP.put("598", "Pool Trailer Design");
            // Porsche (4 codes)
            WMI_MAP.put("LZU", "Porsche");
            WMI_MAP.put("WP0", "Porsche");
            WMI_MAP.put("WP1", "Porsche");
            WMI_MAP.put("WPZ", "Porsche");
            // Porteon Electric Vehicles (1 codes)
            WMI_MAP.put("5XE", "Porteon Electric Vehicles");
            // Posey Lumber & Mfg. (1 codes)
            WMI_MAP.put("487", "Posey Lumber & Mfg.");
            // Power Sports Factory Dba Yamati Motorcycles (1 codes)
            WMI_MAP.put("5P4", "Power Sports Factory Dba Yamati Motorcycles");
            // Pratt Industries (1 codes)
            WMI_MAP.put("7XM", "Pratt Industries");
            // Pratt Intermodal Chassis LLC (1 codes)
            WMI_MAP.put("7SP", "Pratt Intermodal Chassis LLC");
            // Pratt Utility Trailers (1 codes)
            WMI_MAP.put("7YS", "Pratt Utility Trailers");
            // Precision (1 codes)
            WMI_MAP.put("7HR", "Precision");
            // Precision Chassis & Engineering, Inc. (1 codes)
            WMI_MAP.put("1U6", "Precision Chassis & Engineering, Inc.");
            // Precision Trailer (1 codes)
            WMI_MAP.put("7KL", "Precision Trailer");
            // Predator Eagle (1 codes)
            WMI_MAP.put("5HV", "Predator Eagle");
            // Premier Trailer Manufacturing, Inc. (1 codes)
            WMI_MAP.put("7TS", "Premier Trailer Manufacturing, Inc.");
            // Premier Trailers INC (1 codes)
            WMI_MAP.put("5B5", "Premier Trailers INC");
            // Prevost (2 codes)
            WMI_MAP.put("2PC", "Prevost");
            WMI_MAP.put("4RK", "Prevost");
            // Prime Trailers (1 codes)
            WMI_MAP.put("72H", "Prime Trailers");
            // Primeline Industries (1 codes)
            WMI_MAP.put("736", "Primeline Industries");
            // Primo Trailers (1 codes)
            WMI_MAP.put("7HZ", "Primo Trailers");
            // Privately Built (1 codes)
            WMI_MAP.put("6U9", "Privately Built");
            // Pro Auto Sales & Salvage, Inc. (1 codes)
            WMI_MAP.put("4PA", "Pro Auto Sales & Salvage, Inc.");
            // Pro-Trak Trailers (1 codes)
            WMI_MAP.put("5BN", "Pro-Trak Trailers");
            // Proform Trailers, Inc. (1 codes)
            WMI_MAP.put("7TJ", "Proform Trailers, Inc.");
            // Proline Trailers (1 codes)
            WMI_MAP.put("5R0", "Proline Trailers");
            // Promark Products Inc. (1 codes)
            WMI_MAP.put("4AA", "Promark Products Inc.");
            // Promatec (1 codes)
            WMI_MAP.put("3PM", "Promatec");
            // Prostar (1 codes)
            WMI_MAP.put("5UG", "Prostar");
            // Proterra (1 codes)
            WMI_MAP.put("7JZ", "Proterra");
            // Prs Holdings, Llc. Dba Rhino Trailers (1 codes)
            WMI_MAP.put("7VW", "Prs Holdings, Llc. Dba Rhino Trailers");
            // Pull Proven Products (1 codes)
            WMI_MAP.put("47K", "Pull Proven Products");
            // Putzmeister (1 codes)
            WMI_MAP.put("WPU", "Putzmeister");
            // Pyramid (1 codes)
            WMI_MAP.put("16R", "Pyramid");
            // Qianjiang Motorcycles (1 codes)
            WMI_MAP.put("LAW", "Qianjiang Motorcycles");
            // Qingdao Singamas (1 codes)
            WMI_MAP.put("L81", "Qingdao Singamas");
            // Qingqi (1 codes)
            WMI_MAP.put("LAE", "Qingqi");
    }

    private static void initWMI8() {
            // Qipai (1 codes)
            WMI_MAP.put("LXA", "Qipai");
            // Quality Cargo (1 codes)
            WMI_MAP.put("50Z", "Quality Cargo");
            // Quality Craft Corp. (1 codes)
            WMI_MAP.put("4B8", "Quality Craft Corp.");
            // Quality Electric Systems (1 codes)
            WMI_MAP.put("7JA", "Quality Electric Systems");
            // Quality Products (1 codes)
            WMI_MAP.put("49Z", "Quality Products");
            // Quality Steel & Aluminum Products (1 codes)
            WMI_MAP.put("5LE", "Quality Steel & Aluminum Products");
            // Quality Tow, LLC (1 codes)
            WMI_MAP.put("731", "Quality Tow, LLC");
            // Quality Trailer & Rv's (1 codes)
            WMI_MAP.put("4K5", "Quality Trailer & Rv's");
            // Quality Trailer Enterprises (1 codes)
            WMI_MAP.put("550", "Quality Trailer Enterprises");
            // Quality Trailers Ohio, Inc. (1 codes)
            WMI_MAP.put("7RA", "Quality Trailers Ohio, Inc.");
            // Quantya Sa (1 codes)
            WMI_MAP.put("TDM", "Quantya Sa");
            // Qunsheng Group (1 codes)
            WMI_MAP.put("L4G", "Qunsheng Group");
            // R & B Industries (1 codes)
            WMI_MAP.put("5D0", "R & B Industries");
            // R & M Trailer Mfg. Inc. (1 codes)
            WMI_MAP.put("55Z", "R & M Trailer Mfg. Inc.");
            // R And S Trailers Inc. (1 codes)
            WMI_MAP.put("406", "R And S Trailers Inc.");
            // R&b Fabrication (1 codes)
            WMI_MAP.put("5JH", "R&b Fabrication");
            // R-Vision (2 codes)
            WMI_MAP.put("4WY", "R-Vision");
            WMI_MAP.put("51V", "R-Vision");
            // RAM-Lin (1 codes)
            WMI_MAP.put("1RL", "RAM-Lin");
            // Racersrig (1 codes)
            WMI_MAP.put("7LB", "Racersrig");
            // Rage'n, Inc. (1 codes)
            WMI_MAP.put("5PM", "Rage'n, Inc.");
            // Rainier Truck And Chassis (1 codes)
            WMI_MAP.put("58W", "Rainier Truck And Chassis");
            // Ramirez (1 codes)
            WMI_MAP.put("3AE", "Ramirez");
            // Randon (1 codes)
            WMI_MAP.put("9AD", "Randon");
            // Randon North America LLC (1 codes)
            WMI_MAP.put("7UA", "Randon North America LLC");
            // Range (1 codes)
            WMI_MAP.put("1XL", "Range");
            // Ranger Boat (2 codes)
            WMI_MAP.put("4WR", "Ranger Boat");
            WMI_MAP.put("5K6", "Ranger Boat");
            // Ranger Trailers (1 codes)
            WMI_MAP.put("536", "Ranger Trailers");
            // Rap (1 codes)
            WMI_MAP.put("SA1", "Rap");
            // Rawmaxx (1 codes)
            WMI_MAP.put("3EV", "Rawmaxx");
            // Rawrr (2 codes)
            WMI_MAP.put("727", "Rawrr");
            WMI_MAP.put("7UV", "Rawrr");
            // Rayttle (1 codes)
            WMI_MAP.put("SKP", "Rayttle");
            // Rb Fabrication LLC (1 codes)
            WMI_MAP.put("4BF", "Rb Fabrication LLC");
            // Rbd (1 codes)
            WMI_MAP.put("5CZ", "Rbd");
            // Rc Motorsports (1 codes)
            WMI_MAP.put("5P8", "Rc Motorsports");
            // Rebell Innovation (1 codes)
            WMI_MAP.put("2RD", "Rebell Innovation");
            // Rebuilders & Sandblasters, INC (1 codes)
            WMI_MAP.put("12J", "Rebuilders & Sandblasters, INC");
            // Red Oak Mfg (1 codes)
            WMI_MAP.put("52W", "Red Oak Mfg");
            // Redi-Haul (1 codes)
            WMI_MAP.put("47S", "Redi-Haul");
            // Ree (2 codes)
            WMI_MAP.put("7VV", "Ree");
            WMI_MAP.put("SJ1", "Ree");
            // Regal Raptor (1 codes)
            WMI_MAP.put("LFU", "Regal Raptor");
            // Reid's Trailer (1 codes)
            WMI_MAP.put("11R", "Reid's Trailer");
            // Reinke Manufacturing Company, INC (1 codes)
            WMI_MAP.put("4C6", "Reinke Manufacturing Company, INC");
            // Reiser (1 codes)
            WMI_MAP.put("55L", "Reiser");
            // Reitnouer INC (1 codes)
            WMI_MAP.put("1RN", "Reitnouer INC");
            // Reliance, Alloy, Comet, Sturdyweld (1 codes)
            WMI_MAP.put("5RE", "Reliance, Alloy, Comet, Sturdyweld");
            // Remeq (1 codes)
            WMI_MAP.put("2RE", "Remeq");
            // Remolques El Aguila 602 (1 codes)
            WMI_MAP.put("3H5", "Remolques El Aguila 602");
            // Remorques Action Air Trailers International Inc. (1 codes)
            WMI_MAP.put("2RN", "Remorques Action Air Trailers International Inc.");
            // Renaissance (1 codes)
            WMI_MAP.put("4HR", "Renaissance");
            // Renault (24 codes)
            WMI_MAP.put("1XM", "Renault");
            WMI_MAP.put("93Y", "Renault");
            WMI_MAP.put("MCE", "Renault");
            WMI_MAP.put("VF1", "Renault");
            WMI_MAP.put("VF2", "Renault");
            WMI_MAP.put("VF5", "Renault");
            WMI_MAP.put("VF6", "Renault");
            WMI_MAP.put("VFK", "Renault");
            WMI_MAP.put("VFL", "Renault");
            WMI_MAP.put("VFN", "Renault");
            WMI_MAP.put("VFR", "Renault");
            WMI_MAP.put("VFS", "Renault");
            WMI_MAP.put("VFV", "Renault");
            WMI_MAP.put("VFW", "Renault");
            WMI_MAP.put("VSR", "Renault");
            WMI_MAP.put("VSY", "Renault");
            WMI_MAP.put("X5L", "Renault");
            WMI_MAP.put("X7A", "Renault");
            WMI_MAP.put("X7J", "Renault");
            WMI_MAP.put("X7L", "Renault");
            WMI_MAP.put("XMA", "Renault");
            WMI_MAP.put("XTH", "Renault");
            WMI_MAP.put("XUJ", "Renault");
            WMI_MAP.put("XWP", "Renault");
            // Respo (1 codes)
            WMI_MAP.put("V61", "Respo");
            // Retract-O-Craft, Inc. (1 codes)
            WMI_MAP.put("421", "Retract-O-Craft, Inc.");
            // Retro (1 codes)
            WMI_MAP.put("59C", "Retro");
            // Retting Enterprises, Inc. Dba Retco (1 codes)
            WMI_MAP.put("4JM", "Retting Enterprises, Inc. Dba Retco");
            // Rhea's Trailer Sales, Inc. (1 codes)
            WMI_MAP.put("46X", "Rhea's Trailer Sales, Inc.");
            // Rhino (1 codes)
            WMI_MAP.put("RKC", "Rhino");
            // Rhino Chassis (1 codes)
            WMI_MAP.put("RNV", "Rhino Chassis");
            // Rhino, Prime Cargo (1 codes)
            WMI_MAP.put("7NP", "Rhino, Prime Cargo");
            // Rhm (1 codes)
            WMI_MAP.put("7JY", "Rhm");
            // Rice Trailers (1 codes)
            WMI_MAP.put("4RW", "Rice Trailers");
            // Richardson Rice Trailers LTD (1 codes)
            WMI_MAP.put("SDR", "Richardson Rice Trailers LTD");
            // Ride (1 codes)
            WMI_MAP.put("99L", "Ride");
            // Ride On Ride Off  (1 codes)
            WMI_MAP.put("7PJ", "Ride On Ride Off ");
            // Ringo (1 codes)
            WMI_MAP.put("5M7", "Ringo");
            // Rinnai (1 codes)
            WMI_MAP.put("R8C", "Rinnai");
            // Risen Trailers LLC (1 codes)
            WMI_MAP.put("73A", "Risen Trailers LLC");
            // Rivercraft (1 codes)
            WMI_MAP.put("7GA", "Rivercraft");
            // Riverside Travel Trailer (1 codes)
            WMI_MAP.put("521", "Riverside Travel Trailer");
            // Rivian (2 codes)
            WMI_MAP.put("7FC", "Rivian");
            WMI_MAP.put("7PD", "Rivian");
            // Rjk&h INC (1 codes)
            WMI_MAP.put("1VU", "Rjk&h INC");
            // Rmart (1 codes)
            WMI_MAP.put("7NU", "Rmart");
            // Rms Trailers (1 codes)
            WMI_MAP.put("7RF", "Rms Trailers");
            // Road Boss Trailer Mfg. (1 codes)
            WMI_MAP.put("5Z0", "Road Boss Trailer Mfg.");
            // Road Dog (1 codes)
            WMI_MAP.put("7TC", "Road Dog");
            // Road King Trailers (1 codes)
            WMI_MAP.put("5KZ", "Road King Trailers");
            // Road King Trailers Of Florida (1 codes)
            WMI_MAP.put("5MU", "Road King Trailers Of Florida");
            // Road Runner (1 codes)
            WMI_MAP.put("2RA", "Road Runner");
            // Roadmaster (1 codes)
            WMI_MAP.put("1RF", "Roadmaster");
            // Roadmaster Industries, INC (1 codes)
            WMI_MAP.put("4HF", "Roadmaster Industries, INC");
            // Roadmaster LLC (1 codes)
            WMI_MAP.put("5DT", "Roadmaster LLC");
            // Roam (1 codes)
            WMI_MAP.put("71K", "Roam");
            // Roberts Metal Manufacturing Company (1 codes)
            WMI_MAP.put("465", "Roberts Metal Manufacturing Company");
            // Rock Line Products (1 codes)
            WMI_MAP.put("512", "Rock Line Products");
            // Rock Solid Cargo (1 codes)
            WMI_MAP.put("7H2", "Rock Solid Cargo");
            // Rocket International, Inc. (1 codes)
            WMI_MAP.put("4YB", "Rocket International, Inc.");
            // Rocket Trailers (1 codes)
            WMI_MAP.put("7KJ", "Rocket Trailers");
            // Rocking R Enterprises INC (1 codes)
            WMI_MAP.put("4PY", "Rocking R Enterprises INC");
            // Rockwood (1 codes)
            WMI_MAP.put("1RW", "Rockwood");
            // Rodco Manufacturing Incorporated (1 codes)
            WMI_MAP.put("47E", "Rodco Manufacturing Incorporated");
            // Rog/Venu (1 codes)
            WMI_MAP.put("7XF", "Rog/Venu");
            // Rogers (1 codes)
            WMI_MAP.put("1RB", "Rogers");
            // Rogers Welding (1 codes)
            WMI_MAP.put("7GR", "Rogers Welding");
            // Rogue Industries, Inc. (1 codes)
            WMI_MAP.put("18Y", "Rogue Industries, Inc.");
            // Roketa (1 codes)
            WMI_MAP.put("5RY", "Roketa");
            // Rokon (1 codes)
            WMI_MAP.put("1YJ", "Rokon");
            // Rolco Trailers (1 codes)
            WMI_MAP.put("1R0", "Rolco Trailers");
            // Rolls-Royce (4 codes)
            WMI_MAP.put("SBC", "Rolls-Royce");
            WMI_MAP.put("SCA", "Rolls-Royce");
            WMI_MAP.put("SLA", "Rolls-Royce");
            WMI_MAP.put("SPV", "Rolls-Royce");
            // Romarco (1 codes)
            WMI_MAP.put("9F5", "Romarco");
            // Roseburg Trailer Works (1 codes)
            WMI_MAP.put("5U0", "Roseburg Trailer Works");
            // Rosenbauer Motors,llc (1 codes)
            WMI_MAP.put("54F", "Rosenbauer Motors,llc");
            // Rotair (1 codes)
            WMI_MAP.put("7MV", "Rotair");
            // Rotofab INC (1 codes)
            WMI_MAP.put("2RH", "Rotofab INC");
            // Rove Lite (1 codes)
            WMI_MAP.put("55M", "Rove Lite");
            // Rover (5 codes)
            WMI_MAP.put("SAR", "Rover");
            WMI_MAP.put("SD1", "Rover");
            WMI_MAP.put("SL0", "Rover");
            WMI_MAP.put("SRR", "Rover");
            WMI_MAP.put("VTL", "Rover");
            // Royal Alloy (2 codes)
            WMI_MAP.put("L5R", "Royal Alloy");
            WMI_MAP.put("MLW", "Royal Alloy");
            // Royal Cargo, LLC (1 codes)
            WMI_MAP.put("5LA", "Royal Cargo, LLC");
            // Royal Electric Vehicle (1 codes)
            WMI_MAP.put("7NJ", "Royal Electric Vehicle");
            // Royal Enfield (21 codes)
            WMI_MAP.put("MBF", "Royal Enfield");
            WMI_MAP.put("ME9", "Royal Enfield");
            WMI_MAP.put("MEA", "Royal Enfield");
            WMI_MAP.put("MEB", "Royal Enfield");
            WMI_MAP.put("MEC", "Royal Enfield");
            WMI_MAP.put("MED", "Royal Enfield");
            WMI_MAP.put("MEH", "Royal Enfield");
            WMI_MAP.put("MEJ", "Royal Enfield");
            WMI_MAP.put("MEK", "Royal Enfield");
            WMI_MAP.put("MEL", "Royal Enfield");
            WMI_MAP.put("MEM", "Royal Enfield");
            WMI_MAP.put("MEN", "Royal Enfield");
            WMI_MAP.put("MEP", "Royal Enfield");
            WMI_MAP.put("MER", "Royal Enfield");
            WMI_MAP.put("MES", "Royal Enfield");
            WMI_MAP.put("MET", "Royal Enfield");
            WMI_MAP.put("MEU", "Royal Enfield");
            WMI_MAP.put("MEV", "Royal Enfield");
            WMI_MAP.put("MEW", "Royal Enfield");
            WMI_MAP.put("MEY", "Royal Enfield");
            WMI_MAP.put("MEZ", "Royal Enfield");
            // Royals (2 codes)
            WMI_MAP.put("19F", "Royals");
            WMI_MAP.put("19T", "Royals");
            // Rsts Trailers (1 codes)
            WMI_MAP.put("735", "Rsts Trailers");
            // Rtm Group (1 codes)
            WMI_MAP.put("9UH", "Rtm Group");
            // Rudes Riggs (1 codes)
            WMI_MAP.put("5X0", "Rudes Riggs");
            // Ruff & Tuff Electric Vehicles (1 codes)
            WMI_MAP.put("5UH", "Ruff & Tuff Electric Vehicles");
            // Rydon (1 codes)
            WMI_MAP.put("732", "Rydon");
            // Ryvid (1 codes)
            WMI_MAP.put("7UJ", "Ryvid");
            // S & B Trailers (1 codes)
            WMI_MAP.put("51F", "S & B Trailers");
            // S & S Trailers (1 codes)
            WMI_MAP.put("5KV", "S & S Trailers");
            // S C Trailers (1 codes)
            WMI_MAP.put("534", "S C Trailers");
            // S&s Motorsports (1 codes)
            WMI_MAP.put("5VM", "S&s Motorsports");
            // SAIC (47 codes)
            WMI_MAP.put("LM5", "SAIC");
            WMI_MAP.put("LMD", "SAIC");
            WMI_MAP.put("LME", "SAIC");
            WMI_MAP.put("LMF", "SAIC");
            WMI_MAP.put("LMH", "SAIC");
            WMI_MAP.put("LMJ", "SAIC");
            WMI_MAP.put("LMK", "SAIC");
            WMI_MAP.put("LML", "SAIC");
            WMI_MAP.put("LMN", "SAIC");
            WMI_MAP.put("LMP", "SAIC");
            WMI_MAP.put("LMR", "SAIC");
            WMI_MAP.put("LMS", "SAIC");
            WMI_MAP.put("LMT", "SAIC");
            WMI_MAP.put("LMU", "SAIC");
            WMI_MAP.put("LMV", "SAIC");
            WMI_MAP.put("LMW", "SAIC");
            WMI_MAP.put("LMX", "SAIC");
            WMI_MAP.put("LMY", "SAIC");
            WMI_MAP.put("LMZ", "SAIC");
            WMI_MAP.put("LS1", "SAIC");
            WMI_MAP.put("LS2", "SAIC");
            WMI_MAP.put("LS3", "SAIC");
            WMI_MAP.put("LS4", "SAIC");
            WMI_MAP.put("LS6", "SAIC");
            WMI_MAP.put("LS7", "SAIC");
            WMI_MAP.put("LS8", "SAIC");
            WMI_MAP.put("LS9", "SAIC");
            WMI_MAP.put("LSA", "SAIC");
            WMI_MAP.put("LSB", "SAIC");
            WMI_MAP.put("LSC", "SAIC");
            WMI_MAP.put("LSD", "SAIC");
            WMI_MAP.put("LSE", "SAIC");
            WMI_MAP.put("LSG", "SAIC");
            WMI_MAP.put("LSH", "SAIC");
            WMI_MAP.put("LSJ", "SAIC");
            WMI_MAP.put("LSK", "SAIC");
            WMI_MAP.put("LSL", "SAIC");
            WMI_MAP.put("LSM", "SAIC");
            WMI_MAP.put("LSN", "SAIC");
            WMI_MAP.put("LSP", "SAIC");
            WMI_MAP.put("LSR", "SAIC");
            WMI_MAP.put("LSS", "SAIC");
            WMI_MAP.put("LST", "SAIC");
            WMI_MAP.put("LSU", "SAIC");
            WMI_MAP.put("LSW", "SAIC");
            WMI_MAP.put("LSX", "SAIC");
            WMI_MAP.put("LSZ", "SAIC");
            // SEG (1 codes)
            WMI_MAP.put("WCH", "SEG");
            // SSC (1 codes)
            WMI_MAP.put("SSC", "SSC");
            // Saab (49 codes)
            WMI_MAP.put("3G0", "Saab");
            WMI_MAP.put("5S3", "Saab");
            WMI_MAP.put("VTG", "Saab");
            WMI_MAP.put("YE1", "Saab");
            WMI_MAP.put("YED", "Saab");
            WMI_MAP.put("YK1", "Saab");
            WMI_MAP.put("YK2", "Saab");
            WMI_MAP.put("YK3", "Saab");
            WMI_MAP.put("YK4", "Saab");
            WMI_MAP.put("YK5", "Saab");
            WMI_MAP.put("YK6", "Saab");
            WMI_MAP.put("YK7", "Saab");
            WMI_MAP.put("YK8", "Saab");
            WMI_MAP.put("YK9", "Saab");
            WMI_MAP.put("YKA", "Saab");
            WMI_MAP.put("YKB", "Saab");
            WMI_MAP.put("YKC", "Saab");
            WMI_MAP.put("YKD", "Saab");
            WMI_MAP.put("YKE", "Saab");
            WMI_MAP.put("YKF", "Saab");
            WMI_MAP.put("YKG", "Saab");
            WMI_MAP.put("YKH", "Saab");
            WMI_MAP.put("YKJ", "Saab");
            WMI_MAP.put("YKK", "Saab");
            WMI_MAP.put("YKL", "Saab");
            WMI_MAP.put("YKM", "Saab");
            WMI_MAP.put("YKN", "Saab");
            WMI_MAP.put("YKP", "Saab");
            WMI_MAP.put("YKR", "Saab");
            WMI_MAP.put("YKS", "Saab");
            WMI_MAP.put("YKT", "Saab");
            WMI_MAP.put("YKU", "Saab");
            WMI_MAP.put("YKV", "Saab");
            WMI_MAP.put("YKW", "Saab");
            WMI_MAP.put("YKX", "Saab");
            WMI_MAP.put("YKY", "Saab");
            WMI_MAP.put("YKZ", "Saab");
            WMI_MAP.put("YS3", "Saab");
            WMI_MAP.put("YTN", "Saab");
            WMI_MAP.put("YTP", "Saab");
            WMI_MAP.put("YTR", "Saab");
            WMI_MAP.put("YTS", "Saab");
            WMI_MAP.put("YTT", "Saab");
            WMI_MAP.put("YTU", "Saab");
            WMI_MAP.put("YTV", "Saab");
            WMI_MAP.put("YTW", "Saab");
            WMI_MAP.put("YTX", "Saab");
            WMI_MAP.put("YTY", "Saab");
            WMI_MAP.put("YTZ", "Saab");
            // Sabertooth (2 codes)
            WMI_MAP.put("55G", "Sabertooth");
            WMI_MAP.put("55H", "Sabertooth");
            // Sacin (1 codes)
            WMI_MAP.put("L3J", "Sacin");
            // Salty's Manufacturing, LTD (1 codes)
            WMI_MAP.put("5XH", "Salty's Manufacturing, LTD");
            // Salvation Trailers (1 codes)
            WMI_MAP.put("7GG", "Salvation Trailers");
            // Sam's (1 codes)
            WMI_MAP.put("11Y", "Sam's");
            // Samson (1 codes)
            WMI_MAP.put("1VN", "Samson");
            // San Diego Custom Trailer & Liquid Tank Mfg. (1 codes)
            WMI_MAP.put("4A6", "San Diego Custom Trailer & Liquid Tank Mfg.");
            // Santana (15 codes)
            WMI_MAP.put("LZT", "Santana");
            WMI_MAP.put("VLA", "Santana");
            WMI_MAP.put("VLB", "Santana");
            WMI_MAP.put("VLC", "Santana");
            WMI_MAP.put("VLD", "Santana");
            WMI_MAP.put("VLK", "Santana");
            WMI_MAP.put("VLL", "Santana");
            WMI_MAP.put("VLM", "Santana");
            WMI_MAP.put("VLN", "Santana");
            WMI_MAP.put("VLP", "Santana");
            WMI_MAP.put("VLR", "Santana");
            WMI_MAP.put("VLT", "Santana");
            WMI_MAP.put("VSL", "Santana");
            WMI_MAP.put("VSU", "Santana");
            WMI_MAP.put("VUA", "Santana");
            // Satellite Industries Dba Satellite Suites (1 codes)
            WMI_MAP.put("7PX", "Satellite Industries Dba Satellite Suites");
            // Saturn (4 codes)
            WMI_MAP.put("1G8", "Saturn");
            WMI_MAP.put("3GS", "Saturn");
            WMI_MAP.put("4NT", "Saturn");
            WMI_MAP.put("5GZ", "Saturn");
            // Sauttis LLC (1 codes)
            WMI_MAP.put("7XW", "Sauttis LLC");
            // Sawyer Trailers LLC (1 codes)
            WMI_MAP.put("71H", "Sawyer Trailers LLC");
            // Sc Autosports (1 codes)
            WMI_MAP.put("7XP", "Sc Autosports");
            // Scag Power Equipment (1 codes)
            WMI_MAP.put("7TP", "Scag Power Equipment");
            // Scammell (1 codes)
            WMI_MAP.put("SBS", "Scammell");
            // Scamp (1 codes)
            WMI_MAP.put("1S7", "Scamp");
            // Scania (47 codes)
            WMI_MAP.put("9BS", "Scania");
            WMI_MAP.put("SCG", "Scania");
            WMI_MAP.put("SCK", "Scania");
            WMI_MAP.put("SCL", "Scania");
            WMI_MAP.put("SCM", "Scania");
            WMI_MAP.put("SCN", "Scania");
            WMI_MAP.put("SCP", "Scania");
            WMI_MAP.put("SCR", "Scania");
            WMI_MAP.put("SCS", "Scania");
            WMI_MAP.put("SCT", "Scania");
            WMI_MAP.put("SCU", "Scania");
            WMI_MAP.put("SCV", "Scania");
            WMI_MAP.put("SCW", "Scania");
            WMI_MAP.put("SCX", "Scania");
            WMI_MAP.put("SCY", "Scania");
            WMI_MAP.put("SCZ", "Scania");
            WMI_MAP.put("YE2", "Scania");
            WMI_MAP.put("YS1", "Scania");
            WMI_MAP.put("YS2", "Scania");
            WMI_MAP.put("YS4", "Scania");
            WMI_MAP.put("YS5", "Scania");
            WMI_MAP.put("YS6", "Scania");
            WMI_MAP.put("YS7", "Scania");
            WMI_MAP.put("YS8", "Scania");
            WMI_MAP.put("YSA", "Scania");
            WMI_MAP.put("YSB", "Scania");
            WMI_MAP.put("YSC", "Scania");
            WMI_MAP.put("YSD", "Scania");
            WMI_MAP.put("YSE", "Scania");
            WMI_MAP.put("YSF", "Scania");
            WMI_MAP.put("YSG", "Scania");
            WMI_MAP.put("YSH", "Scania");
            WMI_MAP.put("YSJ", "Scania");
            WMI_MAP.put("YSK", "Scania");
            WMI_MAP.put("YSL", "Scania");
            WMI_MAP.put("YSM", "Scania");
            WMI_MAP.put("YSN", "Scania");
            WMI_MAP.put("YSP", "Scania");
            WMI_MAP.put("YSR", "Scania");
            WMI_MAP.put("YSS", "Scania");
            WMI_MAP.put("YST", "Scania");
            WMI_MAP.put("YSU", "Scania");
            WMI_MAP.put("YSV", "Scania");
            WMI_MAP.put("YSW", "Scania");
            WMI_MAP.put("YSX", "Scania");
            WMI_MAP.put("YSY", "Scania");
            WMI_MAP.put("YSZ", "Scania");
            // Schmitz (1 codes)
            WMI_MAP.put("WSM", "Schmitz");
            // Scona (3 codes)
            WMI_MAP.put("2DE", "Scona");
            WMI_MAP.put("2PL", "Scona");
            WMI_MAP.put("53U", "Scona");
            // Scootercar (1 codes)
            WMI_MAP.put("R2A", "Scootercar");
            // Scorpion Trailers (1 codes)
            WMI_MAP.put("7WF", "Scorpion Trailers");
            // Scorpion Trailers USA (1 codes)
            WMI_MAP.put("72P", "Scorpion Trailers USA");
            // Scottsman Manufacturing Co., Inc. (1 codes)
            WMI_MAP.put("45S", "Scottsman Manufacturing Co., Inc.");
            // Scout (1 codes)
            WMI_MAP.put("7WA", "Scout");
            // Sea (1 codes)
            WMI_MAP.put("7SE", "Sea");
            // Seahisun (1 codes)
            WMI_MAP.put("R77", "Seahisun");
            // Sealion Metal Fabricators (1 codes)
            WMI_MAP.put("45L", "Sealion Metal Fabricators");
            // Seangles (1 codes)
            WMI_MAP.put("72M", "Seangles");
            // Seat (26 codes)
            WMI_MAP.put("VLS", "Seat");
            WMI_MAP.put("VLU", "Seat");
            WMI_MAP.put("VLV", "Seat");
            WMI_MAP.put("VLW", "Seat");
            WMI_MAP.put("VLX", "Seat");
            WMI_MAP.put("VLY", "Seat");
            WMI_MAP.put("VLZ", "Seat");
            WMI_MAP.put("VS3", "Seat");
            WMI_MAP.put("VS4", "Seat");
            WMI_MAP.put("VS5", "Seat");
            WMI_MAP.put("VS8", "Seat");
            WMI_MAP.put("VSF", "Seat");
            WMI_MAP.put("VSM", "Seat");
            WMI_MAP.put("VSS", "Seat");
            WMI_MAP.put("VSZ", "Seat");
            WMI_MAP.put("VTS", "Seat");
            WMI_MAP.put("VTU", "Seat");
            WMI_MAP.put("VUR", "Seat");
            WMI_MAP.put("VUS", "Seat");
            WMI_MAP.put("VUT", "Seat");
            WMI_MAP.put("VUU", "Seat");
            WMI_MAP.put("VUV", "Seat");
            WMI_MAP.put("VUW", "Seat");
            WMI_MAP.put("VUX", "Seat");
            WMI_MAP.put("VUY", "Seat");
            WMI_MAP.put("VUZ", "Seat");
            // Seed Cargo (1 codes)
            WMI_MAP.put("7PK", "Seed Cargo");
            // Sevic (1 codes)
            WMI_MAP.put("7Z3", "Sevic");
            // Sf Motors Inc. (1 codes)
            WMI_MAP.put("7HT", "Sf Motors Inc.");
            // Shandong Baoya New Energy Vehicle (1 codes)
            WMI_MAP.put("L13", "Shandong Baoya New Energy Vehicle");
            // Shandong Liangzi Power Co. Ltd. (1 codes)
            WMI_MAP.put("L6F", "Shandong Liangzi Power Co. Ltd.");
            // Shanghai Fu Quan Automobile Manufactory Co., Ltd. (1 codes)
            WMI_MAP.put("L7Z", "Shanghai Fu Quan Automobile Manufactory Co., Ltd.");
            // Shanghai Honling Motorcycle Manufacture (1 codes)
            WMI_MAP.put("LLA", "Shanghai Honling Motorcycle Manufacture");
            // Shanghai Howhit Machinery Manufacture (1 codes)
            WMI_MAP.put("L6K", "Shanghai Howhit Machinery Manufacture");
            // Shansu (1 codes)
            WMI_MAP.put("R36", "Shansu");
            // Shasta (1 codes)
            WMI_MAP.put("1TS", "Shasta");
            // Shay Reproduction (1 codes)
            WMI_MAP.put("1HW", "Shay Reproduction");
            // Shelby (1 codes)
            WMI_MAP.put("5CX", "Shelby");
            // Sheller-Globe Corporation (1 codes)
            WMI_MAP.put("18G", "Sheller-Globe Corporation");
            // Shenzhen Greenwheel Electric Vehicle (1 codes)
            WMI_MAP.put("LHA", "Shenzhen Greenwheel Electric Vehicle");
            // Shepherd Mfg & Dist (1 codes)
            WMI_MAP.put("4X7", "Shepherd Mfg & Dist");
            // Sherman + Reilly (1 codes)
            WMI_MAP.put("123", "Sherman + Reilly");
            // Shivers Utility Trailer (1 codes)
            WMI_MAP.put("5D1", "Shivers Utility Trailer");
            // Shockwave Motors (1 codes)
            WMI_MAP.put("58N", "Shockwave Motors");
            // Shoreland'r (1 codes)
            WMI_MAP.put("1MD", "Shoreland'r");
            // Shoremaster (1 codes)
            WMI_MAP.put("4D0", "Shoremaster");
            // Sierra Lsv (1 codes)
            WMI_MAP.put("7XZ", "Sierra Lsv");
            // Sierra Motor Corporation (1 codes)
            WMI_MAP.put("7FM", "Sierra Motor Corporation");
            // Sikeston Trailer Sales (1 codes)
            WMI_MAP.put("438", "Sikeston Trailer Sales");
            // Silver Eagle Manufacturing Company (1 codes)
            WMI_MAP.put("1U3", "Silver Eagle Manufacturing Company");
            // Silver Star Trailers (1 codes)
            WMI_MAP.put("5GS", "Silver Star Trailers");
            // Silverback (1 codes)
            WMI_MAP.put("7XG", "Silverback");
            // Silvercat Trailer Company LLC (1 codes)
            WMI_MAP.put("7T2", "Silvercat Trailer Company LLC");
    }

    private static void initWMI9() {
            // Silvermountain Trailers (1 codes)
            WMI_MAP.put("2SJ", "Silvermountain Trailers");
            // Sivo (1 codes)
            WMI_MAP.put("7Z2", "Sivo");
            // Six Wheel Wonder (1 codes)
            WMI_MAP.put("18D", "Six Wheel Wonder");
            // Sj (1 codes)
            WMI_MAP.put("7T4", "Sj");
            // Sjt Trailers (1 codes)
            WMI_MAP.put("7M4", "Sjt Trailers");
            // Skeeter Products (1 codes)
            WMI_MAP.put("7FU", "Skeeter Products");
            // Skinny Guy Campers (1 codes)
            WMI_MAP.put("7Z1", "Skinny Guy Campers");
            // Skipper B (1 codes)
            WMI_MAP.put("1SZ", "Skipper B");
            // Skoda (2 codes)
            WMI_MAP.put("SSK", "Skoda");
            WMI_MAP.put("XZV", "Skoda");
            // Skwatter Trailer Co. (1 codes)
            WMI_MAP.put("4XD", "Skwatter Trailer Co.");
            // Skyblue (1 codes)
            WMI_MAP.put("R8F", "Skyblue");
            // Skyline Corporation (22 codes)
            WMI_MAP.put("19D", "Skyline Corporation");
            WMI_MAP.put("19E", "Skyline Corporation");
            WMI_MAP.put("1SD", "Skyline Corporation");
            WMI_MAP.put("1SE", "Skyline Corporation");
            WMI_MAP.put("1SF", "Skyline Corporation");
            WMI_MAP.put("1SG", "Skyline Corporation");
            WMI_MAP.put("1SH", "Skyline Corporation");
            WMI_MAP.put("1SJ", "Skyline Corporation");
            WMI_MAP.put("1SL", "Skyline Corporation");
            WMI_MAP.put("1SN", "Skyline Corporation");
            WMI_MAP.put("1SV", "Skyline Corporation");
            WMI_MAP.put("1SY", "Skyline Corporation");
            WMI_MAP.put("49E", "Skyline Corporation");
            WMI_MAP.put("4BV", "Skyline Corporation");
            WMI_MAP.put("4DV", "Skyline Corporation");
            WMI_MAP.put("4N6", "Skyline Corporation");
            WMI_MAP.put("4NC", "Skyline Corporation");
            WMI_MAP.put("4SR", "Skyline Corporation");
            WMI_MAP.put("4SW", "Skyline Corporation");
            WMI_MAP.put("5JJ", "Skyline Corporation");
            WMI_MAP.put("5JK", "Skyline Corporation");
            WMI_MAP.put("5KH", "Skyline Corporation");
            // Slate (2 codes)
            WMI_MAP.put("71T", "Slate");
            WMI_MAP.put("71V", "Slate");
            // Sleek Craft, Inc. (1 codes)
            WMI_MAP.put("4C2", "Sleek Craft, Inc.");
            // Slingshot (1 codes)
            WMI_MAP.put("57X", "Slingshot");
            // Slip Stream (1 codes)
            WMI_MAP.put("4FC", "Slip Stream");
            // Smart (3 codes)
            WMI_MAP.put("WEC", "Smart");
            WMI_MAP.put("WED", "Smart");
            WMI_MAP.put("WME", "Smart");
            // Smc Trailers (1 codes)
            WMI_MAP.put("7J2", "Smc Trailers");
            // Smiley Riley's Trailer (1 codes)
            WMI_MAP.put("5YT", "Smiley Riley's Trailer");
            // Smp (1 codes)
            WMI_MAP.put("1RC", "Smp");
            // Snake River Trailer (1 codes)
            WMI_MAP.put("5PT", "Snake River Trailer");
            // Sniderbuilt Trailers (1 codes)
            WMI_MAP.put("7G8", "Sniderbuilt Trailers");
            // Sno-Bird (1 codes)
            WMI_MAP.put("18S", "Sno-Bird");
            // Snowbear (1 codes)
            WMI_MAP.put("2SW", "Snowbear");
            // Solana (1 codes)
            WMI_MAP.put("71L", "Solana");
            // Solar Motors Inc. (1 codes)
            WMI_MAP.put("7WW", "Solar Motors Inc.");
            // Solaris (1 codes)
            WMI_MAP.put("XU8", "Solaris");
            // Solectria (1 codes)
            WMI_MAP.put("5BP", "Solectria");
            // Sonbuilt (1 codes)
            WMI_MAP.put("7L0", "Sonbuilt");
            // South Georgia Cargo (1 codes)
            WMI_MAP.put("54G", "South Georgia Cargo");
            // Southern Heritage Trailers LLC (1 codes)
            WMI_MAP.put("5JB", "Southern Heritage Trailers LLC");
            // Southwest/Tcp (1 codes)
            WMI_MAP.put("4FU", "Southwest/Tcp");
            // Soversky (2 codes)
            WMI_MAP.put("R2T", "Soversky");
            WMI_MAP.put("R3M", "Soversky");
            // Spark Intermodal Equipment Inc. (1 codes)
            WMI_MAP.put("7KR", "Spark Intermodal Equipment Inc.");
            // Spartan Cargo (1 codes)
            WMI_MAP.put("50X", "Spartan Cargo");
            // Spartan Intimidator (1 codes)
            WMI_MAP.put("3HF", "Spartan Intimidator");
            // Spectre Manufacturing, Inc. (1 codes)
            WMI_MAP.put("4W8", "Spectre Manufacturing, Inc.");
            // Spi Manufacturing, Inc. (1 codes)
            WMI_MAP.put("5AK", "Spi Manufacturing, Inc.");
            // Spira (1 codes)
            WMI_MAP.put("59U", "Spira");
            // Spirit Trailer Mfg. (1 codes)
            WMI_MAP.put("468", "Spirit Trailer Mfg.");
            // Sport Boat Trailers (1 codes)
            WMI_MAP.put("4FB", "Sport Boat Trailers");
            // Sportscoach (1 codes)
            WMI_MAP.put("1TJ", "Sportscoach");
            // Sportsman (1 codes)
            WMI_MAP.put("1BT", "Sportsman");
            // Sportsman Trailers (1 codes)
            WMI_MAP.put("1NS", "Sportsman Trailers");
            // Spreuer & Son (1 codes)
            WMI_MAP.put("1HU", "Spreuer & Son");
            // SsangYong (2 codes)
            WMI_MAP.put("KPK", "SsangYong");
            WMI_MAP.put("KPT", "SsangYong");
            // Ssangyong (1 codes)
            WMI_MAP.put("X96", "Ssangyong");
            // Ssr Motorsports (4 codes)
            WMI_MAP.put("L4H", "Ssr Motorsports");
            WMI_MAP.put("L7K", "Ssr Motorsports");
            WMI_MAP.put("LHJ", "Ssr Motorsports");
            WMI_MAP.put("LY4", "Ssr Motorsports");
            // St Certification Service (usa) Co., Ltd. (1 codes)
            WMI_MAP.put("5YS", "St Certification Service (usa) Co., Ltd.");
            // Stag Trailers Mfg Llc. (1 codes)
            WMI_MAP.put("7L4", "Stag Trailers Mfg Llc.");
            // Stagecoach Trailers (1 codes)
            WMI_MAP.put("5NY", "Stagecoach Trailers");
            // Stallion Manufacturing LLC (1 codes)
            WMI_MAP.put("7SW", "Stallion Manufacturing LLC");
            // Standard Iron (2 codes)
            WMI_MAP.put("71C", "Standard Iron");
            WMI_MAP.put("7ZR", "Standard Iron");
            // Standard Motor Corporation (1 codes)
            WMI_MAP.put("RFR", "Standard Motor Corporation");
            // Stanley Trailers (2 codes)
            WMI_MAP.put("7X4", "Stanley Trailers");
            WMI_MAP.put("7XV", "Stanley Trailers");
            // Star Custom (1 codes)
            WMI_MAP.put("14Y", "Star Custom");
            // Star EV (1 codes)
            WMI_MAP.put("52R", "Star EV");
            // Star Manufacturing INC (1 codes)
            WMI_MAP.put("4ZZ", "Star Manufacturing INC");
            // Starcraft (3 codes)
            WMI_MAP.put("1SA", "Starcraft");
            WMI_MAP.put("1ZE", "Starcraft");
            WMI_MAP.put("2SA", "Starcraft");
            // Starfire (1 codes)
            WMI_MAP.put("7Y4", "Starfire");
            // Stark Future (1 codes)
            WMI_MAP.put("UDU", "Stark Future");
            // Starlite Trailers (1 codes)
            WMI_MAP.put("13Y", "Starlite Trailers");
            // Stauffer Mfg. (1 codes)
            WMI_MAP.put("1VG", "Stauffer Mfg.");
            // Stc (1 codes)
            WMI_MAP.put("2SF", "Stc");
            // Ste (1 codes)
            WMI_MAP.put("7ZK", "Ste");
            // Stealth Trailers (1 codes)
            WMI_MAP.put("71X", "Stealth Trailers");
            // Steco, INC (1 codes)
            WMI_MAP.put("5EW", "Steco, INC");
            // Steel Prep (1 codes)
            WMI_MAP.put("5EC", "Steel Prep");
            // Stehl Tow (1 codes)
            WMI_MAP.put("531", "Stehl Tow");
            // Stellar Industies Inc. (1 codes)
            WMI_MAP.put("7F6", "Stellar Industies Inc.");
            // Sterling (2 codes)
            WMI_MAP.put("2WL", "Sterling");
            WMI_MAP.put("JLS", "Sterling");
            // Sterling Truck (4 codes)
            WMI_MAP.put("3F6", "Sterling Truck");
            WMI_MAP.put("3SD", "Sterling Truck");
            WMI_MAP.put("480", "Sterling Truck");
            WMI_MAP.put("49H", "Sterling Truck");
            // Stiles Trailer Company (1 codes)
            WMI_MAP.put("5KR", "Stiles Trailer Company");
            // Storm (1 codes)
            WMI_MAP.put("52K", "Storm");
            // Stoughton Trailers (1 codes)
            WMI_MAP.put("1DW", "Stoughton Trailers");
            // Street Steel Motorsports (1 codes)
            WMI_MAP.put("5XS", "Street Steel Motorsports");
            // Streme Trailer Mfg (1 codes)
            WMI_MAP.put("5GV", "Streme Trailer Mfg");
            // Strick Commercial Trailer (2 codes)
            WMI_MAP.put("1S1", "Strick Commercial Trailer");
            WMI_MAP.put("3BD", "Strick Commercial Trailer");
            // Stroker Cycles INC (1 codes)
            WMI_MAP.put("48D", "Stroker Cycles INC");
            // Strong Arm Trailers, LLC (1 codes)
            WMI_MAP.put("7SD", "Strong Arm Trailers, LLC");
            // Subaru (7 codes)
            WMI_MAP.put("4S3", "Subaru");
            WMI_MAP.put("4S4", "Subaru");
            WMI_MAP.put("JF1", "Subaru");
            WMI_MAP.put("JF2", "Subaru");
            WMI_MAP.put("JF3", "Subaru");
            WMI_MAP.put("JF4", "Subaru");
            WMI_MAP.put("JF5", "Subaru");
            // Sukuli (1 codes)
            WMI_MAP.put("HY2", "Sukuli");
            // Sumec (1 codes)
            WMI_MAP.put("R5C", "Sumec");
            // Summit Trailer (1 codes)
            WMI_MAP.put("59K", "Summit Trailer");
            // Summit Trailers (1 codes)
            WMI_MAP.put("1S8", "Summit Trailers");
            // Sun Country (1 codes)
            WMI_MAP.put("585", "Sun Country");
            // Sun-Lite (1 codes)
            WMI_MAP.put("1S4", "Sun-Lite");
            // Sunday Carts LLC (1 codes)
            WMI_MAP.put("7WJ", "Sunday Carts LLC");
            // Sundowner (1 codes)
            WMI_MAP.put("13S", "Sundowner");
            // Sunhou (1 codes)
            WMI_MAP.put("LCS", "Sunhou");
            // Sunnybrook (1 codes)
            WMI_MAP.put("54C", "Sunnybrook");
            // Sunshine Wholesale (1 codes)
            WMI_MAP.put("4MU", "Sunshine Wholesale");
            // Sunwize (1 codes)
            WMI_MAP.put("734", "Sunwize");
            // Superior Aluminum Trailer Mfg. (1 codes)
            WMI_MAP.put("48A", "Superior Aluminum Trailer Mfg.");
            // Superior Coaches (1 codes)
            WMI_MAP.put("41S", "Superior Coaches");
            // Superior Trailers Of Georgia (1 codes)
            WMI_MAP.put("4M8", "Superior Trailers Of Georgia");
            // Supermach (1 codes)
            WMI_MAP.put("RX2", "Supermach");
            // Supertrail Manufacturing Co., Inc. (1 codes)
            WMI_MAP.put("45D", "Supertrail Manufacturing Co., Inc.");
            // Supreme Corporation (1 codes)
            WMI_MAP.put("1SU", "Supreme Corporation");
            // Sure-Load Trailers (1 codes)
            WMI_MAP.put("535", "Sure-Load Trailers");
            // Sureride Trailer Manufacturing (1 codes)
            WMI_MAP.put("4VN", "Sureride Trailer Manufacturing");
            // Surron (1 codes)
            WMI_MAP.put("HU3", "Surron");
            // Suzhou Eagle Electric Vehicle (1 codes)
            WMI_MAP.put("L4F", "Suzhou Eagle Electric Vehicle");
            // Suzuki (40 codes)
            WMI_MAP.put("2S2", "Suzuki");
            WMI_MAP.put("2S3", "Suzuki");
            WMI_MAP.put("5SA", "Suzuki");
            WMI_MAP.put("5Z6", "Suzuki");
            WMI_MAP.put("JKS", "Suzuki");
            WMI_MAP.put("JS1", "Suzuki");
            WMI_MAP.put("JS2", "Suzuki");
            WMI_MAP.put("JS3", "Suzuki");
            WMI_MAP.put("JS4", "Suzuki");
            WMI_MAP.put("JS5", "Suzuki");
            WMI_MAP.put("JS6", "Suzuki");
            WMI_MAP.put("JS7", "Suzuki");
            WMI_MAP.put("JS8", "Suzuki");
            WMI_MAP.put("JS9", "Suzuki");
            WMI_MAP.put("JSA", "Suzuki");
            WMI_MAP.put("JSB", "Suzuki");
            WMI_MAP.put("JSC", "Suzuki");
            WMI_MAP.put("JSD", "Suzuki");
            WMI_MAP.put("JSE", "Suzuki");
            WMI_MAP.put("JSG", "Suzuki");
            WMI_MAP.put("JSH", "Suzuki");
            WMI_MAP.put("JSJ", "Suzuki");
            WMI_MAP.put("JSK", "Suzuki");
            WMI_MAP.put("JSL", "Suzuki");
            WMI_MAP.put("JSZ", "Suzuki");
            WMI_MAP.put("LKL", "Suzuki");
            WMI_MAP.put("LKM", "Suzuki");
            WMI_MAP.put("LM1", "Suzuki");
            WMI_MAP.put("LM4", "Suzuki");
            WMI_MAP.put("LMC", "Suzuki");
            WMI_MAP.put("LN1", "Suzuki");
            WMI_MAP.put("MA3", "Suzuki");
            WMI_MAP.put("MBS", "Suzuki");
            WMI_MAP.put("MCS", "Suzuki");
            WMI_MAP.put("MLC", "Suzuki");
            WMI_MAP.put("RFD", "Suzuki");
            WMI_MAP.put("VSE", "Suzuki");
            WMI_MAP.put("VTJ", "Suzuki");
            WMI_MAP.put("VTT", "Suzuki");
            WMI_MAP.put("ZES", "Suzuki");
            // Svn-Cart (1 codes)
            WMI_MAP.put("SH3", "Svn-Cart");
            // Sweitzer Companies (1 codes)
            WMI_MAP.put("4GU", "Sweitzer Companies");
            // Switch  (1 codes)
            WMI_MAP.put("56M", "Switch ");
            // Sylvansport (1 codes)
            WMI_MAP.put("5WH", "Sylvansport");
            // T & D Enterprises (1 codes)
            WMI_MAP.put("5UR", "T & D Enterprises");
            // T & T Enterprises & Mfg., LLC (1 codes)
            WMI_MAP.put("5EZ", "T & T Enterprises & Mfg., LLC");
            // T&l Manufacturing Co., Inc. (1 codes)
            WMI_MAP.put("483", "T&l Manufacturing Co., Inc.");
            // TM (1 codes)
            WMI_MAP.put("ZDT", "TM");
            // TVR (1 codes)
            WMI_MAP.put("STA", "TVR");
            // TVS (3 codes)
            WMI_MAP.put("ME1", "TVS");
            WMI_MAP.put("ME3", "TVS");
            WMI_MAP.put("ME4", "TVS");
            // Tailg (1 codes)
            WMI_MAP.put("H7K", "Tailg");
            // Tailgater Trailers (1 codes)
            WMI_MAP.put("7LP", "Tailgater Trailers");
            // Taiwan Golden Bee (1 codes)
            WMI_MAP.put("RFC", "Taiwan Golden Bee");
            // Taiwan Helio Technology Co. (1 codes)
            WMI_MAP.put("RKZ", "Taiwan Helio Technology Co.");
            // Taizhou Nebula Power Co., LTD (1 codes)
            WMI_MAP.put("L06", "Taizhou Nebula Power Co., LTD");
            // Talbert (1 codes)
            WMI_MAP.put("40F", "Talbert");
            // Talbot (1 codes)
            WMI_MAP.put("VFG", "Talbot");
            // Tan Thanh (1 codes)
            WMI_MAP.put("RMT", "Tan Thanh");
            // Tank (1 codes)
            WMI_MAP.put("LZN", "Tank");
            // Tank Sports (1 codes)
            WMI_MAP.put("L4T", "Tank Sports");
            // Tansa (1 codes)
            WMI_MAP.put("3VD", "Tansa");
            // Taotao (2 codes)
            WMI_MAP.put("L5N", "Taotao");
            WMI_MAP.put("L9N", "Taotao");
            // Tara (1 codes)
            WMI_MAP.put("7YY", "Tara");
            // Target Trailer (1 codes)
            WMI_MAP.put("5H0", "Target Trailer");
            // Tarnel USA (1 codes)
            WMI_MAP.put("5PY", "Tarnel USA");
            // Tarter Industries (tarter West) (1 codes)
            WMI_MAP.put("57F", "Tarter Industries (tarter West)");
            // Tata (2 codes)
            WMI_MAP.put("MAT", "Tata");
            WMI_MAP.put("MCT", "Tata");
            // Taylor Trailers (1 codes)
            WMI_MAP.put("5H3", "Taylor Trailers");
            // Taylor-Dunn (1 codes)
            WMI_MAP.put("5ZY", "Taylor-Dunn");
            // Tazzari (1 codes)
            WMI_MAP.put("ZRG", "Tazzari");
            // Tebben Enterprises (1 codes)
            WMI_MAP.put("4ZP", "Tebben Enterprises");
            // Technical Mobile Structures, Inc. (1 codes)
            WMI_MAP.put("49G", "Technical Mobile Structures, Inc.");
            // Techsys Chassis, Inc. (1 codes)
            WMI_MAP.put("4UY", "Techsys Chassis, Inc.");
            // Tee Nee (1 codes)
            WMI_MAP.put("1TY", "Tee Nee");
            // Teemak (1 codes)
            WMI_MAP.put("7W7", "Teemak");
            // Teko Inc. (1 codes)
            WMI_MAP.put("71N", "Teko Inc.");
            // Temisko (1 codes)
            WMI_MAP.put("2TM", "Temisko");
            // Temsa (1 codes)
            WMI_MAP.put("NLT", "Temsa");
            // Tennessee Trailers (1 codes)
            WMI_MAP.put("1TP", "Tennessee Trailers");
            // Terberg Benschop B.v. (1 codes)
            WMI_MAP.put("XLW", "Terberg Benschop B.v.");
            // Terberg Taylor (1 codes)
            WMI_MAP.put("7ZL", "Terberg Taylor");
            // Terex Advance Mixer (1 codes)
            WMI_MAP.put("5DG", "Terex Advance Mixer");
            // Terex USA LLC (1 codes)
            WMI_MAP.put("4ZJ", "Terex USA LLC");
            // Terrell (1 codes)
            WMI_MAP.put("12R", "Terrell");
            // Teske Manufacturing (1 codes)
            WMI_MAP.put("5ER", "Teske Manufacturing");
            // Tesla (6 codes)
            WMI_MAP.put("5YJ", "Tesla");
            WMI_MAP.put("7G2", "Tesla");
            WMI_MAP.put("7SA", "Tesla");
            WMI_MAP.put("LR1", "Tesla");
            WMI_MAP.put("LRW", "Tesla");
            WMI_MAP.put("SFZ", "Tesla");
            // Teton International (1 codes)
            WMI_MAP.put("4M7", "Teton International");
            // Tex Fab Mfg, LLC (1 codes)
            WMI_MAP.put("7MX", "Tex Fab Mfg, LLC");
            // Texan Truck Body Co (1 codes)
            WMI_MAP.put("4TJ", "Texan Truck Body Co");
            // Texas Best Trailer Sales & Service (1 codes)
            WMI_MAP.put("5JF", "Texas Best Trailer Sales & Service");
            // Texas Bragg Enterprises (1 codes)
            WMI_MAP.put("17X", "Texas Bragg Enterprises");
            // Texas Pride Trailers (1 codes)
            WMI_MAP.put("7HC", "Texas Pride Trailers");
            // Texas Push Off (1 codes)
            WMI_MAP.put("7NV", "Texas Push Off");
            // Texas Trailer Service (1 codes)
            WMI_MAP.put("4HU", "Texas Trailer Service");
            // Texoma Trailers (1 codes)
            WMI_MAP.put("50F", "Texoma Trailers");
            // Teyin (1 codes)
            WMI_MAP.put("LM0", "Teyin");
            // Tfk Custom Trailer (1 codes)
            WMI_MAP.put("4EC", "Tfk Custom Trailer");
            // Tgt Manufacturers (1 codes)
            WMI_MAP.put("724", "Tgt Manufacturers");
            // Th!nk (3 codes)
            WMI_MAP.put("1FL", "Th!nk");
            WMI_MAP.put("53T", "Th!nk");
            WMI_MAP.put("YYC", "Th!nk");
            // Thaco (1 codes)
            WMI_MAP.put("RN0", "Thaco");
            // Thaco Trailers (1 codes)
            WMI_MAP.put("RMF", "Thaco Trailers");
            // Thamlev (1 codes)
            WMI_MAP.put("7P7", "Thamlev");
            // Thayco (1 codes)
            WMI_MAP.put("1XV", "Thayco");
            // The Advance Metalworking Co (1 codes)
            WMI_MAP.put("1LP", "The Advance Metalworking Co");
            // The Beevers, Inc. (2 codes)
            WMI_MAP.put("486", "The Beevers, Inc.");
            WMI_MAP.put("4AY", "The Beevers, Inc.");
            // The Dump Trailer Company, LLC (1 codes)
            WMI_MAP.put("7YD", "The Dump Trailer Company, LLC");
            // The Kuker Line (1 codes)
            WMI_MAP.put("41Z", "The Kuker Line");
            // The Lee Co (1 codes)
            WMI_MAP.put("4LC", "The Lee Co");
            // The Scotty Company (1 codes)
            WMI_MAP.put("401", "The Scotty Company");
            // The Toro Company (1 codes)
            WMI_MAP.put("7FH", "The Toro Company");
            // The Vehicle Production Group (1 codes)
            WMI_MAP.put("523", "The Vehicle Production Group");
            // Theurer, Inc. (1 codes)
            WMI_MAP.put("1TA", "Theurer, Inc.");
            // Thomas Built (3 codes)
            WMI_MAP.put("1T7", "Thomas Built");
            WMI_MAP.put("1T8", "Thomas Built");
            WMI_MAP.put("5P0", "Thomas Built");
            // Thomsen (1 codes)
            WMI_MAP.put("188", "Thomsen");
            // Thor Indiana, Inc. (1 codes)
            WMI_MAP.put("4Z2", "Thor Indiana, Inc.");
            // Three Kit (1 codes)
            WMI_MAP.put("4K3", "Three Kit");
            // Thule Trailers A Division Of Thule Towing Systems LLC (1 codes)
            WMI_MAP.put("5XD", "Thule Trailers A Division Of Thule Towing Systems LLC");
            // Thule Trailers, INC/C & C Distributors, Inc. (1 codes)
            WMI_MAP.put("5FG", "Thule Trailers, INC/C & C Distributors, Inc.");
            // Thuro-Bilt, Inc. (1 codes)
            WMI_MAP.put("7GE", "Thuro-Bilt, Inc.");
            // Tianzong (1 codes)
            WMI_MAP.put("H3A", "Tianzong");
            // Tico Manufacturing Division (1 codes)
            WMI_MAP.put("7XC", "Tico Manufacturing Division");
            // Tidewater Trailers (1 codes)
            WMI_MAP.put("5LF", "Tidewater Trailers");
            // Tie Down Engineering, Inc. (1 codes)
            WMI_MAP.put("4T5", "Tie Down Engineering, Inc.");
            // Tiffin Motorhomes, INC (1 codes)
            WMI_MAP.put("5VB", "Tiffin Motorhomes, INC");
            // Tiger Motor Co., Ltd. (1 codes)
            WMI_MAP.put("MLP", "Tiger Motor Co., Ltd.");
            // Tigertx (1 codes)
            WMI_MAP.put("7S3", "Tigertx");
            // Timberwolf Manufacturing Corporation (1 codes)
            WMI_MAP.put("5RZ", "Timberwolf Manufacturing Corporation");
            // Timpte, INC (1 codes)
            WMI_MAP.put("1TD", "Timpte, INC");
            // Titan Imports (1 codes)
            WMI_MAP.put("5UV", "Titan Imports");
            // Titan Manufacturing (1 codes)
            WMI_MAP.put("51L", "Titan Manufacturing");
            // Titan Trailer Mfg (1 codes)
            WMI_MAP.put("4TG", "Titan Trailer Mfg");
            // Titan Trailers Inc. (1 codes)
            WMI_MAP.put("2TV", "Titan Trailers Inc.");
            // Titanium Caravans (1 codes)
            WMI_MAP.put("6R3", "Titanium Caravans");
            // Titanium Cargo Trailers (1 codes)
            WMI_MAP.put("7PL", "Titanium Cargo Trailers");
            // Tk Trailers (1 codes)
            WMI_MAP.put("7HK", "Tk Trailers");
            // Tmc (1 codes)
            WMI_MAP.put("1TU", "Tmc");
            // Tmec (1 codes)
            WMI_MAP.put("L6M", "Tmec");
            // Tnt Trailers (1 codes)
            WMI_MAP.put("5WB", "Tnt Trailers");
            // Tnt, A Division Of Banks Trailer Group (1 codes)
            WMI_MAP.put("5GU", "Tnt, A Division Of Banks Trailer Group");
            // Tom's Trailers, Inc. (1 codes)
            WMI_MAP.put("45T", "Tom's Trailers, Inc.");
            // Tomahawk Trailers (1 codes)
            WMI_MAP.put("7YU", "Tomahawk Trailers");
            // Tomberlin (2 codes)
            WMI_MAP.put("5FC", "Tomberlin");
            WMI_MAP.put("5TS", "Tomberlin");
            // Tomos (1 codes)
            WMI_MAP.put("ZZ1", "Tomos");
            // Tool Trailer USA (jinhua Better Trailer Manufacturing Co., Ltd) (1 codes)
            WMI_MAP.put("H2U", "Tool Trailer USA (jinhua Better Trailer Manufacturing Co., Ltd)");
            // Top Brand (1 codes)
            WMI_MAP.put("5HL", "Top Brand");
            // Top Hat Industries (1 codes)
            WMI_MAP.put("4R7", "Top Hat Industries");
            // Top Tier Trailers (1 codes)
            WMI_MAP.put("7TV", "Top Tier Trailers");
            // Tork Trailers LLC (1 codes)
            WMI_MAP.put("7NC", "Tork Trailers LLC");
            // Torrot Electric Eupoa, S.l. (1 codes)
            WMI_MAP.put("UBM", "Torrot Electric Eupoa, S.l.");
            // Tow Pro LLC (1 codes)
            WMI_MAP.put("5HU", "Tow Pro LLC");
            // Tow Rite Mfg (1 codes)
            WMI_MAP.put("4BA", "Tow Rite Mfg");
            // Tow-It-All (1 codes)
            WMI_MAP.put("5AD", "Tow-It-All");
            // Towblazer (1 codes)
            WMI_MAP.put("5NW", "Towblazer");
            // Towyo (1 codes)
            WMI_MAP.put("7VD", "Towyo");
            // Toyhoyst Inc. (1 codes)
            WMI_MAP.put("5H5", "Toyhoyst Inc.");
            // Toyota (76 codes)
            WMI_MAP.put("2T1", "Toyota");
            WMI_MAP.put("2T2", "Toyota");
            WMI_MAP.put("2T3", "Toyota");
            WMI_MAP.put("3TM", "Toyota");
            WMI_MAP.put("3TY", "Toyota");
            WMI_MAP.put("4T1", "Toyota");
            WMI_MAP.put("4T2", "Toyota");
            WMI_MAP.put("4T3", "Toyota");
            WMI_MAP.put("4T4", "Toyota");
            WMI_MAP.put("4TA", "Toyota");
            WMI_MAP.put("4TB", "Toyota");
            WMI_MAP.put("4TC", "Toyota");
            WMI_MAP.put("4TD", "Toyota");
            WMI_MAP.put("4TE", "Toyota");
            WMI_MAP.put("4TF", "Toyota");
            WMI_MAP.put("5T2", "Toyota");
            WMI_MAP.put("5TB", "Toyota");
            WMI_MAP.put("5TC", "Toyota");
            WMI_MAP.put("5TD", "Toyota");
            WMI_MAP.put("5TE", "Toyota");
            WMI_MAP.put("5TF", "Toyota");
            WMI_MAP.put("5TG", "Toyota");
            WMI_MAP.put("5TH", "Toyota");
            WMI_MAP.put("5TJ", "Toyota");
            WMI_MAP.put("5TK", "Toyota");
            WMI_MAP.put("5TL", "Toyota");
            WMI_MAP.put("5TM", "Toyota");
            WMI_MAP.put("5TN", "Toyota");
            WMI_MAP.put("5TP", "Toyota");
            WMI_MAP.put("5TT", "Toyota");
            WMI_MAP.put("5TU", "Toyota");
            WMI_MAP.put("5TY", "Toyota");
            WMI_MAP.put("5TZ", "Toyota");
            WMI_MAP.put("5YF", "Toyota");
            WMI_MAP.put("5YM", "Toyota");
            WMI_MAP.put("6T1", "Toyota");
            WMI_MAP.put("7MM", "Toyota");
            WMI_MAP.put("7MU", "Toyota");
            WMI_MAP.put("7SV", "Toyota");
            WMI_MAP.put("93R", "Toyota");
            WMI_MAP.put("9BR", "Toyota");
            WMI_MAP.put("JT1", "Toyota");
            WMI_MAP.put("JT2", "Toyota");
            WMI_MAP.put("JT3", "Toyota");
            WMI_MAP.put("JT4", "Toyota");
            WMI_MAP.put("JT5", "Toyota");
            WMI_MAP.put("JT6", "Toyota");
            WMI_MAP.put("JT7", "Toyota");
            WMI_MAP.put("JTA", "Toyota");
            WMI_MAP.put("JTB", "Toyota");
            WMI_MAP.put("JTC", "Toyota");
            WMI_MAP.put("JTD", "Toyota");
            WMI_MAP.put("JTE", "Toyota");
            WMI_MAP.put("JTF", "Toyota");
            WMI_MAP.put("JTG", "Toyota");
            WMI_MAP.put("JTK", "Toyota");
            WMI_MAP.put("JTL", "Toyota");
            WMI_MAP.put("JTM", "Toyota");
            WMI_MAP.put("JTN", "Toyota");
            WMI_MAP.put("JTR", "Toyota");
            WMI_MAP.put("JTS", "Toyota");
            WMI_MAP.put("JTT", "Toyota");
    }

    private static void initWMI10() {
            WMI_MAP.put("JTU", "Toyota");
            WMI_MAP.put("JTV", "Toyota");
            WMI_MAP.put("JTW", "Toyota");
            WMI_MAP.put("JTX", "Toyota");
            WMI_MAP.put("JTY", "Toyota");
            WMI_MAP.put("JTZ", "Toyota");
            WMI_MAP.put("MBJ", "Toyota");
            WMI_MAP.put("NMT", "Toyota");
            WMI_MAP.put("SB1", "Toyota");
            WMI_MAP.put("SJH", "Toyota");
            WMI_MAP.put("VNK", "Toyota");
            WMI_MAP.put("WZ1", "Toyota");
            WMI_MAP.put("X8A", "Toyota");
            WMI_MAP.put("XXU", "Toyota");
            // Tra/Rem (1 codes)
            WMI_MAP.put("4YA", "Tra/Rem");
            // Track Trailer (1 codes)
            WMI_MAP.put("6S4", "Track Trailer");
            // Traffic Transport Engineering (1 codes)
            WMI_MAP.put("1TR", "Traffic Transport Engineering");
            // Trail King Industries (2 codes)
            WMI_MAP.put("1TK", "Trail King Industries");
            WMI_MAP.put("3TK", "Trail King Industries");
            // Trail Master, Inc. (1 codes)
            WMI_MAP.put("5BE", "Trail Master, Inc.");
            // Trail Maxx (1 codes)
            WMI_MAP.put("7WL", "Trail Maxx");
            // Trail One LLC (1 codes)
            WMI_MAP.put("530", "Trail One LLC");
            // Trail-Rite (1 codes)
            WMI_MAP.put("1T0", "Trail-Rite");
            // Trail-Rite LLC (1 codes)
            WMI_MAP.put("5RC", "Trail-Rite LLC");
            // Trailboss (1 codes)
            WMI_MAP.put("4S0", "Trailboss");
            // Trailboss Boat Trailers INC (1 codes)
            WMI_MAP.put("15U", "Trailboss Boat Trailers INC");
            // Trailer (1 codes)
            WMI_MAP.put("6T9", "Trailer");
            // Trailer Baron Of S.c., Inc. (1 codes)
            WMI_MAP.put("532", "Trailer Baron Of S.c., Inc.");
            // Trailer Components Of Florida, Inc. (1 codes)
            WMI_MAP.put("47N", "Trailer Components Of Florida, Inc.");
            // Trailer Corporation Of America, Inc. (1 codes)
            WMI_MAP.put("5JG", "Trailer Corporation Of America, Inc.");
            // Trailer Engineering Co. (1 codes)
            WMI_MAP.put("47M", "Trailer Engineering Co.");
            // Trailer Sales Of Mi (1 codes)
            WMI_MAP.put("53X", "Trailer Sales Of Mi");
            // Trailer Source, Inc. (1 codes)
            WMI_MAP.put("4NN", "Trailer Source, Inc.");
            // Trailer World, Caliber (1 codes)
            WMI_MAP.put("57B", "Trailer World, Caliber");
            // Trailermakers, LLC (1 codes)
            WMI_MAP.put("5XG", "Trailermakers, LLC");
            // Trailers And More (1 codes)
            WMI_MAP.put("54H", "Trailers And More");
            // Trailers Unlimited Of Arlington (1 codes)
            WMI_MAP.put("44U", "Trailers Unlimited Of Arlington");
            // Trailex Inc. (1 codes)
            WMI_MAP.put("1XT", "Trailex Inc.");
            // Trailmanor (1 codes)
            WMI_MAP.put("5NZ", "Trailmanor");
            // Trailmaster (1 codes)
            WMI_MAP.put("1UV", "Trailmaster");
            // Trailmaster, Inc. (1 codes)
            WMI_MAP.put("43K", "Trailmaster, Inc.");
            // Trailmaster/Vanguard (1 codes)
            WMI_MAP.put("45J", "Trailmaster/Vanguard");
            // Trailmax (1 codes)
            WMI_MAP.put("5UC", "Trailmax");
            // Trailmobile (1 codes)
            WMI_MAP.put("1PT", "Trailmobile");
            // Trailon Trailer Corp. (1 codes)
            WMI_MAP.put("5VV", "Trailon Trailer Corp.");
            // Trails West Manufacturing (1 codes)
            WMI_MAP.put("49S", "Trails West Manufacturing");
            // Trailtech Trailers (1 codes)
            WMI_MAP.put("2CU", "Trailtech Trailers");
            // Trans National Trailers, Inc. (1 codes)
            WMI_MAP.put("46V", "Trans National Trailers, Inc.");
            // Transglobal Industries (1 codes)
            WMI_MAP.put("148", "Transglobal Industries");
            // Transhaul, Inc. (1 codes)
            WMI_MAP.put("5KN", "Transhaul, Inc.");
            // Transi-Corp (1 codes)
            WMI_MAP.put("48S", "Transi-Corp");
            // Travalong (1 codes)
            WMI_MAP.put("138", "Travalong");
            // Travalum (1 codes)
            WMI_MAP.put("4DY", "Travalum");
            // Travelmate, LLC (1 codes)
            WMI_MAP.put("52A", "Travelmate, LLC");
            // Travis Body & Trailer, Inc. (1 codes)
            WMI_MAP.put("48X", "Travis Body & Trailer, Inc.");
            // Trax Manufacturing (1 codes)
            WMI_MAP.put("55K", "Trax Manufacturing");
            // Trekker (1 codes)
            WMI_MAP.put("2EV", "Trekker");
            // Tremcar (1 codes)
            WMI_MAP.put("2TL", "Tremcar");
            // Tri State Industries (1 codes)
            WMI_MAP.put("5DL", "Tri State Industries");
            // Tri-Quest, Inc. (1 codes)
            WMI_MAP.put("48E", "Tri-Quest, Inc.");
            // Trident Motor (1 codes)
            WMI_MAP.put("1RG", "Trident Motor");
            // Trime Us, Inc. (1 codes)
            WMI_MAP.put("7V5", "Trime Us, Inc.");
            // Trinity Industries (1 codes)
            WMI_MAP.put("14J", "Trinity Industries");
            // Trinity Trailers (1 codes)
            WMI_MAP.put("5HB", "Trinity Trailers");
            // Triple Crown Trailers, INC (1 codes)
            WMI_MAP.put("1XN", "Triple Crown Trailers, INC");
            // Triple E Industries (1 codes)
            WMI_MAP.put("2LD", "Triple E Industries");
            // Triumph (4 codes)
            WMI_MAP.put("97N", "Triumph");
            WMI_MAP.put("SAT", "Triumph");
            WMI_MAP.put("SMT", "Triumph");
            WMI_MAP.put("STJ", "Triumph");
            // Triumph Trailers (1 codes)
            WMI_MAP.put("2TZ", "Triumph Trailers");
            // Tropos Motors (1 codes)
            WMI_MAP.put("7JM", "Tropos Motors");
            // True Blue Trailers (1 codes)
            WMI_MAP.put("7TD", "True Blue Trailers");
            // Trueline (1 codes)
            WMI_MAP.put("7YX", "Trueline");
            // Truxco (1 codes)
            WMI_MAP.put("7VC", "Truxco");
            // Tts Trailers (1 codes)
            WMI_MAP.put("7ZS", "Tts Trailers");
            // Tube Systems LLC (1 codes)
            WMI_MAP.put("5MS", "Tube Systems LLC");
            // Tuff Dawg (1 codes)
            WMI_MAP.put("7RB", "Tuff Dawg");
            // Tuffdump (1 codes)
            WMI_MAP.put("7ND", "Tuffdump");
            // Tut (2 codes)
            WMI_MAP.put("20E", "Tut");
            WMI_MAP.put("AT5", "Tut");
            // Two-K Manufacturing (1 codes)
            WMI_MAP.put("4A7", "Two-K Manufacturing");
            // Two-Pak Trailer Company Inc. (1 codes)
            WMI_MAP.put("4JD", "Two-Pak Trailer Company Inc.");
            // Tytal (1 codes)
            WMI_MAP.put("3T1", "Tytal");
            // U-Dump Trailers LLC (1 codes)
            WMI_MAP.put("43Z", "U-Dump Trailers LLC");
            // U.s. Built Trailers (1 codes)
            WMI_MAP.put("7JB", "U.s. Built Trailers");
            // UAZ (2 codes)
            WMI_MAP.put("XD2", "UAZ");
            WMI_MAP.put("XTT", "UAZ");
            // USA Motortoys (1 codes)
            WMI_MAP.put("A2B", "USA Motortoys");
            // Ubco (3 codes)
            WMI_MAP.put("7VY", "Ubco");
            WMI_MAP.put("L5X", "Ubco");
            WMI_MAP.put("LR4", "Ubco");
            // Ukeycheyma (5 codes)
            WMI_MAP.put("54S", "Ukeycheyma");
            WMI_MAP.put("54T", "Ukeycheyma");
            WMI_MAP.put("54U", "Ukeycheyma");
            WMI_MAP.put("54V", "Ukeycheyma");
            WMI_MAP.put("54W", "Ukeycheyma");
            // Ulb Corporation (2 codes)
            WMI_MAP.put("KUS", "Ulb Corporation");
            WMI_MAP.put("KUT", "Ulb Corporation");
            // Ultra (1 codes)
            WMI_MAP.put("7KS", "Ultra");
            // Ultra Acquisition Corporation (1 codes)
            WMI_MAP.put("19Z", "Ultra Acquisition Corporation");
            // Ulv (1 codes)
            WMI_MAP.put("7YF", "Ulv");
            // United Alloy, Inc. (1 codes)
            WMI_MAP.put("7KU", "United Alloy, Inc.");
            // United Expressline (1 codes)
            WMI_MAP.put("48B", "United Expressline");
            // United Trailers (2 codes)
            WMI_MAP.put("56J", "United Trailers");
            WMI_MAP.put("7RX", "United Trailers");
            // Univ (1 codes)
            WMI_MAP.put("H0R", "Univ");
            // Upbeat Co. LTD (1 codes)
            WMI_MAP.put("MRC", "Upbeat Co. LTD");
            // Uprising Engineering USA (1 codes)
            WMI_MAP.put("7T8", "Uprising Engineering USA");
            // Ural (imz-Kazakhstan, Llc) (1 codes)
            WMI_MAP.put("MXV", "Ural (imz-Kazakhstan, Llc)");
            // Ural Sidecars & Solos (1 codes)
            WMI_MAP.put("XTB", "Ural Sidecars & Solos");
            // Us Specialty Vehicles LLC (1 codes)
            WMI_MAP.put("7G6", "Us Specialty Vehicles LLC");
            // Us Tower Corp. (1 codes)
            WMI_MAP.put("50L", "Us Tower Corp.");
            // Us Trailer Manufacturing (1 codes)
            WMI_MAP.put("7HM", "Us Trailer Manufacturing");
            // Utilimaster Motor Corporation (2 codes)
            WMI_MAP.put("45V", "Utilimaster Motor Corporation");
            WMI_MAP.put("45W", "Utilimaster Motor Corporation");
            // Utility (1 codes)
            WMI_MAP.put("1YU", "Utility");
            // Utility Trailer Manufacturer (2 codes)
            WMI_MAP.put("1UY", "Utility Trailer Manufacturer");
            WMI_MAP.put("3UT", "Utility Trailer Manufacturer");
            // Utilitymate (1 codes)
            WMI_MAP.put("52Z", "Utilitymate");
            // V.e. Enterprises (1 codes)
            WMI_MAP.put("5AG", "V.e. Enterprises");
            // V/M Custom Boat Trailers (1 codes)
            WMI_MAP.put("1VM", "V/M Custom Boat Trailers");
            // Vac-Tron Equipment (1 codes)
            WMI_MAP.put("5HZ", "Vac-Tron Equipment");
            // Valiant (1 codes)
            WMI_MAP.put("H0U", "Valiant");
            // Valley Manufacturing LLC (1 codes)
            WMI_MAP.put("7LS", "Valley Manufacturing LLC");
            // Valley Trailers (2 codes)
            WMI_MAP.put("17E", "Valley Trailers");
            WMI_MAP.put("7X6", "Valley Trailers");
            // Van Hool (1 codes)
            WMI_MAP.put("U1V", "Van Hool");
            // Vanclaes (1 codes)
            WMI_MAP.put("XPM", "Vanclaes");
            // Vanderbilt Trailers (1 codes)
            WMI_MAP.put("7S4", "Vanderbilt Trailers");
            // Vanderhall Motor Works (1 codes)
            WMI_MAP.put("7KG", "Vanderhall Motor Works");
            // Vanderhall North America LLC (1 codes)
            WMI_MAP.put("7WB", "Vanderhall North America LLC");
            // Vanguard Industries Of Michigan, Inc. (1 codes)
            WMI_MAP.put("1PA", "Vanguard Industries Of Michigan, Inc.");
            // Vanguard National Trailer Corporation (vntc) (1 codes)
            WMI_MAP.put("5V8", "Vanguard National Trailer Corporation (vntc)");
            // Vanguard Refrigerated Trailer Co.,ltd. (1 codes)
            WMI_MAP.put("2SH", "Vanguard Refrigerated Trailer Co.,ltd.");
            // Vanguard Trailer, Inc. (1 codes)
            WMI_MAP.put("435", "Vanguard Trailer, Inc.");
            // Vanleigh RV (1 codes)
            WMI_MAP.put("7HH", "Vanleigh RV");
            // Vanta (1 codes)
            WMI_MAP.put("73U", "Vanta");
            // Vantage Trailers (1 codes)
            WMI_MAP.put("4E7", "Vantage Trailers");
            // Var Trailers, LLC (1 codes)
            WMI_MAP.put("7PM", "Var Trailers, LLC");
            // Vauxhall (1 codes)
            WMI_MAP.put("SKF", "Vauxhall");
            // Vectrix Sp. Z.o.o. (2 codes)
            WMI_MAP.put("4M0", "Vectrix Sp. Z.o.o.");
            WMI_MAP.put("SZC", "Vectrix Sp. Z.o.o.");
            // Vega Integrated Products (1 codes)
            WMI_MAP.put("5BU", "Vega Integrated Products");
            // Veli (1 codes)
            WMI_MAP.put("R8H", "Veli");
            // Velocifero (1 codes)
            WMI_MAP.put("HSL", "Velocifero");
            // Venom (1 codes)
            WMI_MAP.put("73W", "Venom");
            // Venter (1 codes)
            WMI_MAP.put("ABV", "Venter");
            // Venture Trailers (1 codes)
            WMI_MAP.put("47G", "Venture Trailers");
            // Venturi (1 codes)
            WMI_MAP.put("VFX", "Venturi");
            // Veqor (1 codes)
            WMI_MAP.put("3V3", "Veqor");
            // Ver-Mac (1 codes)
            WMI_MAP.put("2SG", "Ver-Mac");
            // Ver-Mac Inc. (1 codes)
            WMI_MAP.put("7XE", "Ver-Mac Inc.");
            // Verge (1 codes)
            WMI_MAP.put("V6T", "Verge");
            // Vermeer (2 codes)
            WMI_MAP.put("1VR", "Vermeer");
            WMI_MAP.put("56S", "Vermeer");
            // Vermeer Mv Solutions (1 codes)
            WMI_MAP.put("7NW", "Vermeer Mv Solutions");
            // Verucci Motorcycles LLC (2 codes)
            WMI_MAP.put("5WY", "Verucci Motorcycles LLC");
            WMI_MAP.put("VRC", "Verucci Motorcycles LLC");
            // Vespa (2 codes)
            WMI_MAP.put("MEG", "Vespa");
            WMI_MAP.put("ZDV", "Vespa");
            // Vexus Boats (1 codes)
            WMI_MAP.put("7RM", "Vexus Boats");
            // Via Motors, Inc. (2 codes)
            WMI_MAP.put("7U7", "Via Motors, Inc.");
            WMI_MAP.put("7VB", "Via Motors, Inc.");
            // Viking Formed Products (1 codes)
            WMI_MAP.put("1TX", "Viking Formed Products");
            // Viking RV (1 codes)
            WMI_MAP.put("1TV", "Viking RV");
            // Vimo Mobility (1 codes)
            WMI_MAP.put("72A", "Vimo Mobility");
            // Vinfast (1 codes)
            WMI_MAP.put("RLL", "Vinfast");
            // Vironex Of Illinois Inc. (1 codes)
            WMI_MAP.put("46F", "Vironex Of Illinois Inc.");
            // Vision Cargo LLC (1 codes)
            WMI_MAP.put("716", "Vision Cargo LLC");
            // Vision Metals Inc. Dba Ferree Trailer (1 codes)
            WMI_MAP.put("4F7", "Vision Metals Inc. Dba Ferree Trailer");
            // Visionary Metals (1 codes)
            WMI_MAP.put("7HJ", "Visionary Metals");
            // Volkswagen (65 codes)
            WMI_MAP.put("1V1", "Volkswagen");
            WMI_MAP.put("1V2", "Volkswagen");
            WMI_MAP.put("1VW", "Volkswagen");
            WMI_MAP.put("2V4", "Volkswagen");
            WMI_MAP.put("2V8", "Volkswagen");
            WMI_MAP.put("3VV", "Volkswagen");
            WMI_MAP.put("3VW", "Volkswagen");
            WMI_MAP.put("9BW", "Volkswagen");
            WMI_MAP.put("LSV", "Volkswagen");
            WMI_MAP.put("LVW", "Volkswagen");
            WMI_MAP.put("MCW", "Volkswagen");
            WMI_MAP.put("MEX", "Volkswagen");
            WMI_MAP.put("SVW", "Volkswagen");
            WMI_MAP.put("VSP", "Volkswagen");
            WMI_MAP.put("VSV", "Volkswagen");
            WMI_MAP.put("VUC", "Volkswagen");
            WMI_MAP.put("VUD", "Volkswagen");
            WMI_MAP.put("VUE", "Volkswagen");
            WMI_MAP.put("VUG", "Volkswagen");
            WMI_MAP.put("VUH", "Volkswagen");
            WMI_MAP.put("VUJ", "Volkswagen");
            WMI_MAP.put("VUK", "Volkswagen");
            WMI_MAP.put("VUL", "Volkswagen");
            WMI_MAP.put("VUP", "Volkswagen");
            WMI_MAP.put("WR1", "Volkswagen");
            WMI_MAP.put("WTF", "Volkswagen");
            WMI_MAP.put("WV1", "Volkswagen");
            WMI_MAP.put("WV2", "Volkswagen");
            WMI_MAP.put("WV3", "Volkswagen");
            WMI_MAP.put("WV4", "Volkswagen");
            WMI_MAP.put("WV5", "Volkswagen");
            WMI_MAP.put("WV6", "Volkswagen");
            WMI_MAP.put("WV7", "Volkswagen");
            WMI_MAP.put("WV8", "Volkswagen");
            WMI_MAP.put("WV9", "Volkswagen");
            WMI_MAP.put("WVA", "Volkswagen");
            WMI_MAP.put("WVB", "Volkswagen");
            WMI_MAP.put("WVC", "Volkswagen");
            WMI_MAP.put("WVD", "Volkswagen");
            WMI_MAP.put("WVE", "Volkswagen");
            WMI_MAP.put("WVF", "Volkswagen");
            WMI_MAP.put("WVG", "Volkswagen");
            WMI_MAP.put("WVH", "Volkswagen");
            WMI_MAP.put("WVJ", "Volkswagen");
            WMI_MAP.put("WVK", "Volkswagen");
            WMI_MAP.put("WVL", "Volkswagen");
            WMI_MAP.put("WVM", "Volkswagen");
            WMI_MAP.put("WVN", "Volkswagen");
            WMI_MAP.put("WVP", "Volkswagen");
            WMI_MAP.put("WVR", "Volkswagen");
            WMI_MAP.put("WVS", "Volkswagen");
            WMI_MAP.put("WVT", "Volkswagen");
            WMI_MAP.put("WVU", "Volkswagen");
            WMI_MAP.put("WVV", "Volkswagen");
            WMI_MAP.put("WVW", "Volkswagen");
            WMI_MAP.put("WVX", "Volkswagen");
            WMI_MAP.put("WVY", "Volkswagen");
            WMI_MAP.put("WVZ", "Volkswagen");
            WMI_MAP.put("WXP", "Volkswagen");
            WMI_MAP.put("WXX", "Volkswagen");
            WMI_MAP.put("WZZ", "Volkswagen");
            WMI_MAP.put("X8X", "Volkswagen");
            WMI_MAP.put("XW8", "Volkswagen");
            WMI_MAP.put("XWB", "Volkswagen");
            WMI_MAP.put("YBW", "Volkswagen");
            // Volta Motor Company Sl (1 codes)
            WMI_MAP.put("UCV", "Volta Motor Company Sl");
            // Volvo (102 codes)
            WMI_MAP.put("3CE", "Volvo");
            WMI_MAP.put("4V1", "Volvo");
            WMI_MAP.put("4V2", "Volvo");
            WMI_MAP.put("4V3", "Volvo");
            WMI_MAP.put("4V4", "Volvo");
            WMI_MAP.put("4V5", "Volvo");
            WMI_MAP.put("4V6", "Volvo");
            WMI_MAP.put("4VJ", "Volvo");
            WMI_MAP.put("4VL", "Volvo");
            WMI_MAP.put("4VM", "Volvo");
            WMI_MAP.put("7JD", "Volvo");
            WMI_MAP.put("7JR", "Volvo");
            WMI_MAP.put("9BV", "Volvo");
            WMI_MAP.put("JVB", "Volvo");
            WMI_MAP.put("LV2", "Volvo");
            WMI_MAP.put("LV3", "Volvo");
            WMI_MAP.put("LV4", "Volvo");
            WMI_MAP.put("LV5", "Volvo");
            WMI_MAP.put("LV6", "Volvo");
            WMI_MAP.put("LV7", "Volvo");
            WMI_MAP.put("LV8", "Volvo");
            WMI_MAP.put("LV9", "Volvo");
            WMI_MAP.put("LVA", "Volvo");
            WMI_MAP.put("LVB", "Volvo");
            WMI_MAP.put("LVC", "Volvo");
            WMI_MAP.put("LVD", "Volvo");
            WMI_MAP.put("LVE", "Volvo");
            WMI_MAP.put("LVF", "Volvo");
            WMI_MAP.put("LVJ", "Volvo");
            WMI_MAP.put("LVK", "Volvo");
            WMI_MAP.put("LVL", "Volvo");
            WMI_MAP.put("LVM", "Volvo");
            WMI_MAP.put("LVN", "Volvo");
            WMI_MAP.put("LVP", "Volvo");
            WMI_MAP.put("LVT", "Volvo");
            WMI_MAP.put("LVU", "Volvo");
            WMI_MAP.put("LVX", "Volvo");
            WMI_MAP.put("LVY", "Volvo");
            WMI_MAP.put("LVZ", "Volvo");
            WMI_MAP.put("MC1", "Volvo");
            WMI_MAP.put("MC2", "Volvo");
            WMI_MAP.put("MCU", "Volvo");
            WMI_MAP.put("SKV", "Volvo");
            WMI_MAP.put("YB1", "Volvo");
            WMI_MAP.put("YB2", "Volvo");
            WMI_MAP.put("YB3", "Volvo");
            WMI_MAP.put("YLB", "Volvo");
            WMI_MAP.put("YV1", "Volvo");
            WMI_MAP.put("YV2", "Volvo");
            WMI_MAP.put("YV3", "Volvo");
            WMI_MAP.put("YV4", "Volvo");
            WMI_MAP.put("YV5", "Volvo");
            WMI_MAP.put("YV6", "Volvo");
            WMI_MAP.put("YV7", "Volvo");
            WMI_MAP.put("YV8", "Volvo");
            WMI_MAP.put("YV9", "Volvo");
            WMI_MAP.put("YVA", "Volvo");
            WMI_MAP.put("YVB", "Volvo");
            WMI_MAP.put("YVC", "Volvo");
            WMI_MAP.put("YVD", "Volvo");
            WMI_MAP.put("YVE", "Volvo");
            WMI_MAP.put("YVF", "Volvo");
            WMI_MAP.put("YVG", "Volvo");
            WMI_MAP.put("YVH", "Volvo");
            WMI_MAP.put("YVJ", "Volvo");
            WMI_MAP.put("YVK", "Volvo");
            WMI_MAP.put("YVL", "Volvo");
            WMI_MAP.put("YVM", "Volvo");
            WMI_MAP.put("YVN", "Volvo");
            WMI_MAP.put("YVP", "Volvo");
            WMI_MAP.put("YVR", "Volvo");
            WMI_MAP.put("YVS", "Volvo");
            WMI_MAP.put("YVT", "Volvo");
            WMI_MAP.put("YVU", "Volvo");
            WMI_MAP.put("YVV", "Volvo");
            WMI_MAP.put("YVW", "Volvo");
            WMI_MAP.put("YVX", "Volvo");
            WMI_MAP.put("YVY", "Volvo");
            WMI_MAP.put("YVZ", "Volvo");
            WMI_MAP.put("YWA", "Volvo");
            WMI_MAP.put("YWB", "Volvo");
            WMI_MAP.put("YWC", "Volvo");
            WMI_MAP.put("YWD", "Volvo");
            WMI_MAP.put("YWE", "Volvo");
            WMI_MAP.put("YWF", "Volvo");
            WMI_MAP.put("YWG", "Volvo");
            WMI_MAP.put("YWH", "Volvo");
            WMI_MAP.put("YWJ", "Volvo");
            WMI_MAP.put("YWK", "Volvo");
            WMI_MAP.put("YWL", "Volvo");
            WMI_MAP.put("YWM", "Volvo");
            WMI_MAP.put("YWN", "Volvo");
            WMI_MAP.put("YWP", "Volvo");
            WMI_MAP.put("YWR", "Volvo");
            WMI_MAP.put("YWS", "Volvo");
            WMI_MAP.put("YWT", "Volvo");
            WMI_MAP.put("YWU", "Volvo");
            WMI_MAP.put("YWV", "Volvo");
            WMI_MAP.put("YWW", "Volvo");
            WMI_MAP.put("YWX", "Volvo");
            WMI_MAP.put("YWY", "Volvo");
            WMI_MAP.put("YWZ", "Volvo");
            // Volvo Truck (10 codes)
            WMI_MAP.put("3V4", "Volvo Truck");
            WMI_MAP.put("3V6", "Volvo Truck");
            WMI_MAP.put("4VA", "Volvo Truck");
            WMI_MAP.put("4VB", "Volvo Truck");
            WMI_MAP.put("4VC", "Volvo Truck");
            WMI_MAP.put("4VD", "Volvo Truck");
            WMI_MAP.put("4VE", "Volvo Truck");
            WMI_MAP.put("4VG", "Volvo Truck");
            WMI_MAP.put("4VH", "Volvo Truck");
            WMI_MAP.put("4VK", "Volvo Truck");
            // Vortex Motorcycles Co (1 codes)
            WMI_MAP.put("5VX", "Vortex Motorcycles Co");
            // Voyager (1 codes)
            WMI_MAP.put("58H", "Voyager");
            // Voyager Industries (1 codes)
            WMI_MAP.put("50M", "Voyager Industries");
            // Voyager Trailers (1 codes)
            WMI_MAP.put("4JV", "Voyager Trailers");
            // Vt Hackney (1 codes)
            WMI_MAP.put("526", "Vt Hackney");
            // Vx Robotics (1 codes)
            WMI_MAP.put("72N", "Vx Robotics");
            // W-W (1 codes)
            WMI_MAP.put("11W", "W-W");
            // Wabash (5 codes)
            WMI_MAP.put("10B", "Wabash");
            WMI_MAP.put("1JJ", "Wabash");
            WMI_MAP.put("1TT", "Wabash");
            WMI_MAP.put("3E1", "Wabash");
            WMI_MAP.put("5WS", "Wabash");
            // Wabtec Corporation (1 codes)
            WMI_MAP.put("7SH", "Wabtec Corporation");
            // Wacker Neuson Corporation Dba Wacker Neuson (1 codes)
            WMI_MAP.put("5XF", "Wacker Neuson Corporation Dba Wacker Neuson");
            // Walton Trailers (1 codes)
            WMI_MAP.put("7X1", "Walton Trailers");
            // Walton Trailers, LLC (1 codes)
            WMI_MAP.put("7SR", "Walton Trailers, LLC");
            // Wanco (1 codes)
            WMI_MAP.put("5F1", "Wanco");
            // War Hawk, Inc. (1 codes)
            WMI_MAP.put("1X8", "War Hawk, Inc.");
            // Watec, Inc. Dba H & H Trailers Southeast (1 codes)
            WMI_MAP.put("5UW", "Watec, Inc. Dba H & H Trailers Southeast");
            // Weberlane Manufacturing (1 codes)
            WMI_MAP.put("2WV", "Weberlane Manufacturing");
            // Webetter (1 codes)
            WMI_MAP.put("R33", "Webetter");
            // Weekend Warrior Trailers (1 codes)
            WMI_MAP.put("5HR", "Weekend Warrior Trailers");
            // Welchel Enterprises, L.l.c. Dba Cherokee (2 codes)
            WMI_MAP.put("4BJ", "Welchel Enterprises, L.l.c. Dba Cherokee");
            WMI_MAP.put("5PR", "Welchel Enterprises, L.l.c. Dba Cherokee");
            // Wells Cargo (10 codes)
            WMI_MAP.put("1W0", "Wells Cargo");
            WMI_MAP.put("1W4", "Wells Cargo");
            WMI_MAP.put("1WC", "Wells Cargo");
            WMI_MAP.put("1WF", "Wells Cargo");
            WMI_MAP.put("575", "Wells Cargo");
            WMI_MAP.put("7K6", "Wells Cargo");
            WMI_MAP.put("7KA", "Wells Cargo");
            WMI_MAP.put("7KC", "Wells Cargo");
            WMI_MAP.put("7KE", "Wells Cargo");
            WMI_MAP.put("7V0", "Wells Cargo");
            // Wells Western Trailer (1 codes)
            WMI_MAP.put("4EX", "Wells Western Trailer");
            // Wenzhou Light Motorcycle Co. (1 codes)
            WMI_MAP.put("LW0", "Wenzhou Light Motorcycle Co.");
            // Wesco (1 codes)
            WMI_MAP.put("1W7", "Wesco");
            // Wesco Trailer Sales (1 codes)
            WMI_MAP.put("1WR", "Wesco Trailer Sales");
            // West Texas Dollies Inc. (1 codes)
            WMI_MAP.put("3BT", "West Texas Dollies Inc.");
            // West Valley Manufacturing (1 codes)
            WMI_MAP.put("3W1", "West Valley Manufacturing");
            // West-Mark (1 codes)
            WMI_MAP.put("16W", "West-Mark");
            // Western Recreational Vehicles, Inc. (1 codes)
            WMI_MAP.put("18X", "Western Recreational Vehicles, Inc.");
            // Western Star (4 codes)
            WMI_MAP.put("2WE", "Western Star");
            WMI_MAP.put("2WM", "Western Star");
            WMI_MAP.put("5CJ", "Western Star");
            WMI_MAP.put("5CK", "Western Star");
            // Western Trailer Company (1 codes)
            WMI_MAP.put("5DN", "Western Trailer Company");
            // Western World, Inc. (1 codes)
            WMI_MAP.put("46Y", "Western World, Inc.");
            // Westfield (1 codes)
            WMI_MAP.put("SSA", "Westfield");
            // Westinghouse Corporation (1 codes)
            WMI_MAP.put("4JW", "Westinghouse Corporation");
            // Whanlong (1 codes)
            WMI_MAP.put("H1D", "Whanlong");
            // Wheeler Reeler (1 codes)
            WMI_MAP.put("5E3", "Wheeler Reeler");
            // Wheels Unlimited (1 codes)
            WMI_MAP.put("5H6", "Wheels Unlimited");
            // White (3 codes)
            WMI_MAP.put("1WU", "White");
            WMI_MAP.put("1WX", "White");
            WMI_MAP.put("1WY", "White");
            // White River Marine Group (2 codes)
            WMI_MAP.put("4TM", "White River Marine Group");
            WMI_MAP.put("7J5", "White River Marine Group");
            // Whitley Motor Company, Inc. (1 codes)
            WMI_MAP.put("4LX", "Whitley Motor Company, Inc.");
            // Whizzer (1 codes)
            WMI_MAP.put("RF4", "Whizzer");
            // Wildwood Traveler, Inc. (1 codes)
            WMI_MAP.put("42F", "Wildwood Traveler, Inc.");
            // Wilson (1 codes)
            WMI_MAP.put("1W1", "Wilson");
            // Wilson Custom Trailer INC (1 codes)
            WMI_MAP.put("4G8", "Wilson Custom Trailer INC");
            // Wilson Trailer Co. (1 codes)
            WMI_MAP.put("4WW", "Wilson Trailer Co.");
            // Wink Motors INC (2 codes)
            WMI_MAP.put("7YT", "Wink Motors INC");
    }

    private static void initWMI11() {
            WMI_MAP.put("R7S", "Wink Motors INC");
            // Winnebago (3 codes)
            WMI_MAP.put("1WT", "Winnebago");
            WMI_MAP.put("1WV", "Winnebago");
            WMI_MAP.put("1WW", "Winnebago");
            // Wire Wagon (1 codes)
            WMI_MAP.put("4JY", "Wire Wagon");
            // Witte (1 codes)
            WMI_MAP.put("WKE", "Witte");
            // Witzco Challenger Trailers (1 codes)
            WMI_MAP.put("1W8", "Witzco Challenger Trailers");
            // Wolverine (1 codes)
            WMI_MAP.put("13W", "Wolverine");
            // Wood-Mizer Products, Inc. (1 codes)
            WMI_MAP.put("456", "Wood-Mizer Products, Inc.");
            // Woodies (1 codes)
            WMI_MAP.put("7MD", "Woodies");
            // Work Area Protection Corp (1 codes)
            WMI_MAP.put("4NP", "Work Area Protection Corp");
            // Workhorse (2 codes)
            WMI_MAP.put("59P", "Workhorse");
            WMI_MAP.put("59R", "Workhorse");
            // Worthington Trailer L.p. (1 codes)
            WMI_MAP.put("582", "Worthington Trailer L.p.");
            // Worthington Welding Inc. (1 codes)
            WMI_MAP.put("4MV", "Worthington Welding Inc.");
            // Worthy (1 codes)
            WMI_MAP.put("1EZ", "Worthy");
            // Wtm Communications (1 codes)
            WMI_MAP.put("49D", "Wtm Communications");
            // Wuzheng North America (1 codes)
            WMI_MAP.put("L5Z", "Wuzheng North America");
            // Wylie (1 codes)
            WMI_MAP.put("5VU", "Wylie");
            // X-L Specialized Trailers INC (1 codes)
            WMI_MAP.put("4U3", "X-L Specialized Trailers INC");
            // X-On Trailers LLC (1 codes)
            WMI_MAP.put("7LE", "X-On Trailers LLC");
            // Xinben (1 codes)
            WMI_MAP.put("H9X", "Xinben");
            // Xinri E-Veh Hongkong Co., Limited Dba Jiangsu Xinn International Trading (1 codes)
            WMI_MAP.put("R12", "Xinri E-Veh Hongkong Co., Limited Dba Jiangsu Xinn International Trading");
            // Xkeleton Motorcycle (1 codes)
            WMI_MAP.put("5R4", "Xkeleton Motorcycle");
            // Xos (1 codes)
            WMI_MAP.put("7UK", "Xos");
            // Xpeng (17 codes)
            WMI_MAP.put("LXG", "Xpeng");
            WMI_MAP.put("LXH", "Xpeng");
            WMI_MAP.put("LXJ", "Xpeng");
            WMI_MAP.put("LXK", "Xpeng");
            WMI_MAP.put("LXL", "Xpeng");
            WMI_MAP.put("LXM", "Xpeng");
            WMI_MAP.put("LXN", "Xpeng");
            WMI_MAP.put("LXP", "Xpeng");
            WMI_MAP.put("LXR", "Xpeng");
            WMI_MAP.put("LXS", "Xpeng");
            WMI_MAP.put("LXT", "Xpeng");
            WMI_MAP.put("LXU", "Xpeng");
            WMI_MAP.put("LXV", "Xpeng");
            WMI_MAP.put("LXW", "Xpeng");
            WMI_MAP.put("LXX", "Xpeng");
            WMI_MAP.put("LXY", "Xpeng");
            WMI_MAP.put("LXZ", "Xpeng");
            // Xpo (1 codes)
            WMI_MAP.put("7F2", "Xpo");
            // Xtreme Green Products (2 codes)
            WMI_MAP.put("53R", "Xtreme Green Products");
            WMI_MAP.put("5ZZ", "Xtreme Green Products");
            // Yakima Products (1 codes)
            WMI_MAP.put("510", "Yakima Products");
            // Yamaha (28 codes)
            WMI_MAP.put("5Y4", "Yamaha");
            WMI_MAP.put("9C6", "Yamaha");
            WMI_MAP.put("JY4", "Yamaha");
            WMI_MAP.put("JYA", "Yamaha");
            WMI_MAP.put("JYB", "Yamaha");
            WMI_MAP.put("JYC", "Yamaha");
            WMI_MAP.put("JYD", "Yamaha");
            WMI_MAP.put("JYE", "Yamaha");
            WMI_MAP.put("JYF", "Yamaha");
            WMI_MAP.put("JYH", "Yamaha");
            WMI_MAP.put("JYJ", "Yamaha");
            WMI_MAP.put("LBP", "Yamaha");
            WMI_MAP.put("MDZ", "Yamaha");
            WMI_MAP.put("MH3", "Yamaha");
            WMI_MAP.put("RF3", "Yamaha");
            WMI_MAP.put("RK1", "Yamaha");
            WMI_MAP.put("RKR", "Yamaha");
            WMI_MAP.put("VG6", "Yamaha");
            WMI_MAP.put("VG7", "Yamaha");
            WMI_MAP.put("VGD", "Yamaha");
            WMI_MAP.put("VGF", "Yamaha");
            WMI_MAP.put("VGG", "Yamaha");
            WMI_MAP.put("VGL", "Yamaha");
            WMI_MAP.put("YC1", "Yamaha");
            WMI_MAP.put("YES", "Yamaha");
            WMI_MAP.put("ZD0", "Yamaha");
            WMI_MAP.put("ZDY", "Yamaha");
            WMI_MAP.put("ZJY", "Yamaha");
            // Yellowstone (1 codes)
            WMI_MAP.put("745", "Yellowstone");
            // Yieson (1 codes)
            WMI_MAP.put("R61", "Yieson");
            // Yiying (1 codes)
            WMI_MAP.put("HJ5", "Yiying");
            // Yongfu (1 codes)
            WMI_MAP.put("LL0", "Yongfu");
            // Yongkang Mtl Metal Products Co., Ltd. (1 codes)
            WMI_MAP.put("L5T", "Yongkang Mtl Metal Products Co., Ltd.");
            // Young's Welding, Inc. (1 codes)
            WMI_MAP.put("5EP", "Young's Welding, Inc.");
            // Yu An (1 codes)
            WMI_MAP.put("H0L", "Yu An");
            // Yugo (1 codes)
            WMI_MAP.put("VX1", "Yugo");
            // Yutong (1 codes)
            WMI_MAP.put("LZY", "Yutong");
            // ZAZ (1 codes)
            WMI_MAP.put("XUA", "ZAZ");
            // Zanella (1 codes)
            WMI_MAP.put("8A6", "Zanella");
            // Zeekr (1 codes)
            WMI_MAP.put("L6T", "Zeekr");
            // Zenn (1 codes)
            WMI_MAP.put("2FH", "Zenn");
            // Zero Motorcycles (3 codes)
            WMI_MAP.put("538", "Zero Motorcycles");
            WMI_MAP.put("A4Z", "Zero Motorcycles");
            WMI_MAP.put("PAG", "Zero Motorcycles");
            // Zhejiang Kangdi Vehicles (1 codes)
            WMI_MAP.put("L5C", "Zhejiang Kangdi Vehicles");
            // Zhejiang Kinye Motor Vehicle Co., Ltd. (1 codes)
            WMI_MAP.put("LN4", "Zhejiang Kinye Motor Vehicle Co., Ltd.");
            // Zhejiang Leike Machine Industry Co (1 codes)
            WMI_MAP.put("LD6", "Zhejiang Leike Machine Industry Co");
            // Zhejiang Longwise Technology Co (1 codes)
            WMI_MAP.put("L43", "Zhejiang Longwise Technology Co");
            // Zhejiang Xingyue Vehicle Co (1 codes)
            WMI_MAP.put("L4S", "Zhejiang Xingyue Vehicle Co");
            // Zhilong (1 codes)
            WMI_MAP.put("HZ2", "Zhilong");
            // Zhongmao (1 codes)
            WMI_MAP.put("L0H", "Zhongmao");
            // Zhongtai (1 codes)
            WMI_MAP.put("LDY", "Zhongtai");
            // Zhongxing (1 codes)
            WMI_MAP.put("LJ7", "Zhongxing");
            // Ziggy (1 codes)
            WMI_MAP.put("7NE", "Ziggy");
            // Zm Trucks (2 codes)
            WMI_MAP.put("718", "Zm Trucks");
            WMI_MAP.put("7Z8", "Zm Trucks");
            // Znen (1 codes)
            WMI_MAP.put("L5Y", "Znen");
            // Zoe Motors (1 codes)
            WMI_MAP.put("143", "Zoe Motors");
            // Zone Electric Car (1 codes)
            WMI_MAP.put("5F8", "Zone Electric Car");
            // Zoox (1 codes)
            WMI_MAP.put("7Z0", "Zoox");
            // Zrox Ev, Inc. (1 codes)
            WMI_MAP.put("7ZA", "Zrox Ev, Inc.");
            // Zubiria (1 codes)
            WMI_MAP.put("3TZ", "Zubiria");
            // Zurc Trailers (1 codes)
            WMI_MAP.put("3RC", "Zurc Trailers");
            // Zzknown (3 codes)
            WMI_MAP.put("R7D", "Zzknown");
            WMI_MAP.put("R7E", "Zzknown");
            WMI_MAP.put("R7M", "Zzknown");
    }

    /**
     * Get manufacturer from WMI code
     */
    public String getManufacturer(String wmi) {
        if (wmi == null || wmi.length() < 2) {
            return null;
        }

        // Try exact match first
        String manufacturer = WMI_MAP.get(wmi.toUpperCase());
        if (manufacturer != null) {
            return manufacturer;
        }

        // Try with first 2 characters
        if (wmi.length() >= 2) {
            return WMI_MAP.get(wmi.substring(0, 2).toUpperCase());
        }

        return null;
    }

    /**
     * Get manufacturer by prefix (for fallback)
     */
    public String getManufacturerByPrefix(String prefix) {
        if (prefix == null || prefix.length() < 2) {
            return null;
        }

        prefix = prefix.toUpperCase();

        // Check 2-character manufacturers
        switch (prefix) {
            case "1F": return "Ford";
            case "1G": return "General Motors";
            case "1H": return "Honda";
            case "1J": return "Jeep";
            case "1L": return "Lincoln";
            case "1M": return "Mercury/Mack";
            case "1N": return "Nissan";
            case "1V": return "Volkswagen";
            case "1Y": return "Mazda";
            case "2F": return "Ford Canada";
            case "2G": return "General Motors Canada";
            case "2H": return "Honda Canada";
            case "2T": return "Toyota Canada";
            case "3F": return "Ford Mexico";
            case "3G": return "General Motors Mexico";
            case "3H": return "Honda Mexico";
            case "3N": return "Nissan Mexico";
            case "3V": return "Volkswagen Mexico";
            case "4F": return "Mazda USA";
            case "4J": return "Mercedes-Benz USA";
            case "4M": return "Mercury USA";
            case "4S": return "Subaru USA";
            case "4T": return "Toyota USA";
            case "4U": return "BMW USA";
            case "4V": return "Volvo USA";
            case "5F": return "Honda USA";
            case "5L": return "Lincoln USA";
            case "5N": return "Nissan/Infiniti USA";
            case "5T": return "Toyota USA";
            case "5U": return "BMW USA";
            case "5X": return "Hyundai/Kia USA";
            case "5Y": return "Tesla/Toyota USA";
            case "JA": return "Isuzu";
            case "JF": return "Subaru";
            case "JH": return "Honda";
            case "JM": return "Mazda";
            case "JN": return "Nissan";
            case "JT": return "Toyota";
            case "JY": return "Yamaha";
            case "KL": return "Daewoo/GM Korea";
            case "KM": return "Hyundai";
            case "KN": return "Kia";
            case "WA": return "Audi";
            case "WB": return "BMW";
            case "WD": return "Mercedes-Benz";
            case "WF": return "BMW Motorrad";
            case "WM": return "MINI";
            case "WP": return "Porsche";
            case "WU": return "BMW";
            case "WV": return "Volkswagen";
            case "W0": return "Volkswagen Commercial";
            case "ZA": return "Alfa Romeo";
            case "ZC": return "Chrysler Europe";
            case "ZF": return "Ferrari";
            case "ZH": return "Honda Europe";
            case "ZL": return "Lamborghini";
            case "SA": return "Land Rover/Rover";
            case "SB": return "Bentley";
            case "SC": return "Lotus";
            case "SH": return "Honda UK";
            case "SJ": return "Jaguar";
            case "TR": return "Triumph";
            case "TM": return "Toyota UK";
            case "TN": return "Nissan UK";
            case "TY": return "Toyota Europe";
            case "UU": return "Dacia Romania";
            case "VA": return "Volvo Austria";
            case "VF": return "Renault";
            case "VG": return "Peugeot";
            case "VN": return "Citroën";
            case "VR": return "DS Automobiles";
            case "VS": return "SEAT";
            case "VV": return "Volkswagen Spain";
            case "VX": return "Opel/Vauxhall";
            case "XL": return "Lada";
            case "XP": return "Porsche (Russia)";
            case "XT": return "UAZ";
            case "XU": return "AvtoVAZ";
            case "XW": return "GAZ";
            case "YE": return "Mazda Europe";
            case "YH": return "Honda Belgium";
            case "YK": return "Toyota Belgium";
            case "YS": return "Scania";
            case "YT": return "Toyota Europe";
            case "YV": return "Volvo";
            case "ZD": return "Fiat/Dodge Europe";
            case "ZG": return "Maserati";
        }

        return null;
    }

    /**
     * Get region from VIN's first character
     */
    public String getRegion(char firstChar) {
        String region = REGION_MAP.get(firstChar);
        if (region != null) {
            return region;
        }

        // Group regions
        if (firstChar >= '1' && firstChar <= '5') {
            return "North America";
        } else if (firstChar >= '6' && firstChar <= '7') {
            return "Oceania";
        } else if (firstChar >= '8' && firstChar <= '9') {
            return "South America";
        } else if (firstChar >= 'A' && firstChar <= 'H') {
            return "Africa";
        } else if (firstChar >= 'J' && firstChar <= 'R') {
            return "Asia";
        } else if (firstChar >= 'S' && firstChar <= 'Z') {
            return "Europe";
        }

        return "Unknown";
    }
}
