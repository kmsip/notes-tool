||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||
Database Management

    Create separate text file for each collection (if it doesn't exist)
    ---- lõin uue kausta nimega COLLECTIONS, milles sisse me oma .txt failid saame paigutada. Iga Collection on ühe .txt faili nimi, iga faili sisse saab tekitada lühikesi märkmeid, need on meie "notes". -Kaisa

    Load existing file if collection exists
    ---- ühesõnaga - kui sisestatud nimega .txt fail on juba olemas, tehakse see notes toolis lahti

    Persist notes and collections between runs of the tool
    ---- kasutajale peame andma tühja COLLECTIONS folderi, mille sisse ta saab faile luua, mis jäävad alles ka pärast notes tooli sulgemist -Kaisa

Error handling

    Implement input validation for commands and note entries 
    ---- tegin Kevini näpunäidete kohaselt uue faili nimega InputValidator.java, mille sisse tuleb kogu see tühikute eemaldamise, "null" eiramise jne osa teha -Kaisa

    Provide clear error messages, gracefully recovering without crashing
    ---- error messages lähevad ConsoleUI.java sisse -Kaisa

KAISA MUUD MÄRKMED:
---- lõin veel ühe faili, nimega ConsoleUI.java, kuhu sisse peaks tulema kõik see, mida kasutaja näeb. Taaskord Kevini näpunäidete alusel, saame tema pealt maha teha :D 
---- Main.java peaks olema võimalikult minimalistlik, sest selle kaudu paneb kasutaja programmi tööle. Sinna peab minema esiteks kõigi ülejäänud failide import (mis meil notes kaustas on ja asja käivitavad) ja seejärel UI käivitus, midagi sellist.
---- Usage.java peaks vist olema hoopis Usage.txt, lihtsalt infoga tekstifail, mis kuvatakse, kui kasutaja sisestab --help või -h või paneb vale Collection nime
---- ilmselt kogu funktsionaalsuse, mis leiab kaustast COLLECTIONS õige .txt faili, lisab, kustutab, muudab märkmeid jne peaks tegema Notes.java sisse

|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||
Siit edasi saame kirjutada oma päris-README faili, koos vajaliku infoga!! Selle võib teha eraldi branchi ja hiljem siia mergida, kui meil kõik muu on kenasti valmis, tegin mingisuguse outline'i hetkel lihtsalt -Kaisa
Create a README.md that includes:

    Project overview and key features
    Installation prerequisites --> kasutaja peab oskama git repot kloonida, selle jaoks vaja õpetust
    Usage and example commands
    Contributors --> kõige lõpus olemas
-----------------------------------------------------------------------------    

--- THE NOTES TOOL ---

1. ABOUT THE NOTES TOOL
    1.1 Short overview
    1.2 Key features
2. INSTALLATION GUIDE
    2.1 Prerequisites
3. HOW TO USE THE NOTES TOOL
    3.1 Commands
    3.2 Examples
4. CONTRIBUTORS


4. CONTRIBUTORS
Created by:
Kaisa Marie Sipelgas, Kerli Erras, Allan Saariste