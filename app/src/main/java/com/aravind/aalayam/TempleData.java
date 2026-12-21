package com.aravind.aalayam;
import java.util.*;
public class TempleData {
 public static List<Temple> all(){ List<Temple> l=new ArrayList<>();
  l.add(new Temple("Meenakshi Sundareswarar Temple","Madurai","Tamil Nadu","Goddess Meenakshi & Lord Shiva","Morning ~5:00 AM - 12:30 PM; Evening ~4:00 PM - 10:00 PM","Morning poojas from ~5 AM; evening aarti / palliyarai ceremony at night","One of the great Tamil temple cities. Go early morning for calmer darshan."));
  l.add(new Temple("Ramanathaswamy Temple","Rameswaram","Tamil Nadu","Lord Shiva (Jyotirlinga)","Morning ~5:00 AM - 1:00 PM; Evening ~3:00 PM - 9:00 PM","Spatika linga darshan early morning; regular abhishekam through the day","Jyotirlinga and Char Dham. Theertham snanam usually before darshan."));
  l.add(new Temple("Brihadeeswarar Temple","Thanjavur","Tamil Nadu","Lord Shiva","Morning ~6:00 AM - 12:30 PM; Evening ~4:00 PM - 8:30 PM","Morning and evening poojas; pradosham special","UNESCO Chola marvel, Big Temple. Golden hour is beautiful."));
  l.add(new Temple("Kapaleeshwarar Temple","Chennai (Mylapore)","Tamil Nadu","Lord Shiva & Goddess Karpagambal","Morning ~5:30 AM - 12:30 PM; Evening ~4:00 PM - 9:30 PM","6 kaala poojas through the day","Heart of Mylapore. Panguni festival is famous."));
  l.add(new Temple("Arunachaleswarar Temple","Tiruvannamalai","Tamil Nadu","Lord Shiva (Agni lingam)","Morning ~5:30 AM - 12:30 PM; Evening ~3:30 PM - 9:30 PM","Morning / evening poojas; Girivalam on full moon","Pancha Bhoota Agni sthalam. Full-moon Girivalam draws lakhs."));
  l.add(new Temple("Nataraja Temple","Chidambaram","Tamil Nadu","Lord Shiva as Nataraja","Morning ~6:00 AM - 12:00 PM; Evening ~5:00 PM - 10:00 PM","6 kaala poojas; special abhishekam days","Akasha sthalam. Dikshithars conduct poojas."));
  l.add(new Temple("Kamakshi Amman Temple","Kanchipuram","Tamil Nadu","Goddess Kamakshi","Morning ~5:30 AM - 12:15 PM; Evening ~4:00 PM - 8:15 PM","Morning / evening poojas; Friday special","Shakti Peetham. Sugarcane bow and parrot iconography."));
  l.add(new Temple("Ekambareswarar Temple","Kanchipuram","Tamil Nadu","Lord Shiva (Prithvi lingam)","Morning ~6:00 AM - 12:30 PM; Evening ~4:00 PM - 8:30 PM","Morning / evening poojas","Pancha Bhoota earth sthalam, vast prakarams."));
  l.add(new Temple("Ranganathaswamy Temple","Srirangam, Trichy","Tamil Nadu","Lord Vishnu (Ranganatha)","Morning ~6:00 AM - 1:00 PM; Evening ~3:00 PM - 9:00 PM","Vishwaroopam early morning; evening poojas","Largest functioning Hindu temple complex. Vaikunta Ekadasi famous."));
  l.add(new Temple("Palani Murugan Temple","Palani","Tamil Nadu","Lord Murugan","Morning ~5:45 AM - 1:00 PM; Evening ~1:30 PM - 9:00 PM (approx, hill temple)","Abhishekam through the day; panchamirtham prasadam","One of Arupadai Veedu. Steps, winch and rope car options."));
  l.add(new Temple("Tiruchendur Murugan Temple","Tiruchendur","Tamil Nadu","Lord Murugan","Morning ~5:00 AM - 12:00 PM; Evening ~5:00 PM - 9:00 PM","Morning / evening poojas; Soorasamharam festival","Seashore Arupadai Veedu temple."));
  l.add(new Temple("Suchindram Thanumalayan Temple","Suchindram","Tamil Nadu","Brahma, Vishnu & Shiva","Morning ~4:30 AM - 11:30 AM; Evening ~5:00 PM - 8:30 PM","Morning / evening poojas","Trimurti temple near Kanyakumari."));
  l.add(new Temple("Venkateswara Temple","Tirupati / Tirumala","Andhra Pradesh","Lord Venkateswara (Balaji)","Darshan most of the day; Suprabhatam ~3:00 AM (ticketed)","Suprabhatam, Thomala, Archana, Ekanta Seva (ticketed sevas)","Book darshan / seva tickets online in advance. Very crowded."));
  l.add(new Temple("Mallikarjuna Temple","Srisailam","Andhra Pradesh","Lord Shiva & Goddess Bhramaramba","Morning ~4:30 AM - 3:30 PM; Evening ~6:00 PM - 10:00 PM (approx)","Suprabhatam, abhishekam, evening aarti","Jyotirlinga and Shakti Peetham together."));
  l.add(new Temple("Kanaka Durga Temple","Vijayawada","Andhra Pradesh","Goddess Kanaka Durga","Morning ~4:00 AM - 11:30 AM; Evening ~12:00 PM - 9:00 PM (approx)","Morning / evening poojas; Dasara special","On Indrakeeladri hill by Krishna river."));
  l.add(new Temple("Yadadri Lakshmi Narasimha Temple","Yadagirigutta","Telangana","Lord Narasimha","Morning ~4:00 AM - 11:45 AM; Evening ~12:30 PM - 9:30 PM (approx)","Suprabhatam, abhishekam, evening poojas","Renovated hill temple near Hyderabad."));
  l.add(new Temple("Sri Krishna Matha","Udupi","Karnataka","Lord Krishna","Morning ~5:30 AM - 12:00 PM; Evening ~2:00 PM - 9:00 PM (approx)","Morning poojas, maha pooja midday, evening aarti","Darshan through Kanakana Kindi window tradition."));
  l.add(new Temple("Kukke Subramanya Temple","Kukke Subramanya","Karnataka","Lord Subramanya","Morning ~6:00 AM - 1:30 PM; Evening ~3:30 PM - 8:00 PM (approx)","Sarpa samskara and other sevas (book ahead)","Famous for Naga dosha remedies."));
  l.add(new Temple("Dharmasthala Manjunatha Temple","Dharmasthala","Karnataka","Lord Shiva (Manjunatha)","Morning ~6:30 AM - 2:00 PM; Evening ~5:00 PM - 8:30 PM (approx)","Morning / evening poojas; annadanam daily","Known for charity and annadanam."));
  l.add(new Temple("Kollur Mookambika Temple","Kollur","Karnataka","Goddess Mookambika","Morning ~5:00 AM - 1:30 PM; Evening ~3:00 PM - 9:00 PM (approx)","Morning / evening poojas","In Western Ghats foothills; Navratri special."));
  l.add(new Temple("Chamundeshwari Temple","Mysuru","Karnataka","Goddess Chamundeshwari","Morning ~7:30 AM - 2:00 PM; Evening ~3:30 PM - 6:00 PM, 7:30 PM - 9:00 PM (approx)","Morning / evening poojas; Friday & Dasara special","On Chamundi Hill overlooking Mysuru."));
  l.add(new Temple("Sabarimala Ayyappa Temple","Sabarimala","Kerala","Lord Ayyappa","Seasonal: open mainly Mandala-Makaravilakku and monthly pooja days; darshan ~ morning & evening sessions","Neyyabhishekam, Harivarasanam at night closing","Seasonal pilgrimage, virtual queue booking, 41-day vratham tradition."));
  l.add(new Temple("Guruvayur Sri Krishna Temple","Guruvayur","Kerala","Lord Krishna (Guruvayurappan)","Morning ~3:00 AM - 1:30 PM; Evening ~4:30 PM - 9:15 PM (approx)","Nirmalya darshanam ~3 AM; seeveli processions","Nirmalya darshanam early morning is special."));
  l.add(new Temple("Padmanabhaswamy Temple","Thiruvananthapuram","Kerala","Lord Vishnu (Anantha Padmanabha)","Morning sessions ~3:30 AM - 12:00 PM; Evening ~5:00 PM - 7:20 PM (approx, breaks between)","Morning / evening poojas in sessions","Strict dress code. Timings in multiple sessions."));
  l.add(new Temple("Vadakkunnathan Temple","Thrissur","Kerala","Lord Shiva","Morning ~4:00 AM - 11:00 AM; Evening ~5:00 PM - 8:30 PM (approx)","Morning / evening poojas","Thrissur Pooram is held around this temple."));
  l.add(new Temple("Shirdi Sai Baba Temple","Shirdi","Maharashtra","Sai Baba","~4:00 AM - 11:00 PM (approx)","Kakad aarti early morning, noon aarti, dhoop aarti evening, shej aarti night","Book darshan / aarti passes online; Thursdays crowded."));
  l.add(new Temple("Siddhivinayak Temple","Mumbai","Maharashtra","Lord Ganesha","Morning ~5:30 AM - 9:50 PM (approx, breaks on some days)","Kakad aarti early morning; evening aarti","Tuesdays very crowded."));
  l.add(new Temple("Trimbakeshwar Temple","Trimbak, Nashik","Maharashtra","Lord Shiva (Jyotirlinga)","~5:30 AM - 9:00 PM (approx)","Morning abhishekam; Narayan Nagbali etc by booking","Jyotirlinga near Godavari origin."));
  l.add(new Temple("Bhimashankar Temple","Bhimashankar","Maharashtra","Lord Shiva (Jyotirlinga)","~4:30 AM - 9:30 PM (approx)","Morning / evening aarti","Sahyadri forest setting; monsoon scenic."));
  l.add(new Temple("Mahalakshmi Temple","Kolhapur","Maharashtra","Goddess Mahalakshmi (Ambabai)","Morning ~4:30 AM - 10:00 PM (approx)","Kakad aarti, morning / evening poojas","Shakti Peetham; Kirnotsav sun-ray festival."));
  l.add(new Temple("Vitthal Rukmini Temple","Pandharpur","Maharashtra","Lord Vitthal & Rukmini","~4:00 AM - 11:00 PM (approx, breaks may apply)","Kakad aarti, maha pooja, evening aarti","Ashadhi Ekadasi Wari is massive."));
  l.add(new Temple("Somnath Temple","Prabhas Patan","Gujarat","Lord Shiva (Jyotirlinga)","Morning ~6:00 AM - 10:00 PM (approx)","Aarti ~7 AM, 12 noon, 7 PM","First Jyotirlinga, seashore temple. Light & sound show evenings."));
  l.add(new Temple("Dwarkadhish Temple","Dwarka","Gujarat","Lord Krishna","Morning ~6:30 AM - 1:00 PM; Evening ~5:00 PM - 9:30 PM (approx)","Mangala aarti morning, shringar, evening aarti","Char Dham and Sapta Puri."));
  l.add(new Temple("Ambaji Temple","Ambaji","Gujarat","Goddess Amba","Morning ~7:00 AM - 11:30 AM; Evening ~12:30 PM - 9:00 PM (approx, breaks)","Morning / evening aarti","Shakti Peetham; Bhadarvi Poonam fair."));
  l.add(new Temple("Kashi Vishwanath Temple","Varanasi","Uttar Pradesh","Lord Shiva (Jyotirlinga)","~3:00 AM - 11:00 PM (approx)","Mangala aarti ~3 AM (ticketed), midday bhog aarti, sapta rishi aarti evening, shayan aarti night","Book aarti tickets; corridor entry with ID."));
  l.add(new Temple("Ram Mandir","Ayodhya","Uttar Pradesh","Lord Rama","Morning ~7:00 AM - 11:30 AM; Evening ~2:00 PM - 7:00 PM (approx)","Shringar / bhog aarti morning, sandhya aarti evening","New Ram Mandir; aarti passes limited."));
  l.add(new Temple("Krishna Janmabhoomi Temple","Mathura","Uttar Pradesh","Lord Krishna","Morning ~5:00 AM - 12:00 PM; Evening ~4:00 PM - 9:30 PM (approx)","Mangala aarti, evening aarti","Birthplace of Krishna; security checks, no phones inside."));
  l.add(new Temple("Banke Bihari Temple","Vrindavan","Uttar Pradesh","Lord Krishna (Banke Bihari)","Morning ~7:45 AM - 12:00 PM; Evening ~5:30 PM - 9:30 PM (approx; seasonal shifts)","Shringar aarti morning, rajbhog midday, shayan aarti night","Curtain opens/closes repeatedly; very crowded."));
  l.add(new Temple("Kedarnath Temple","Kedarnath","Uttarakhand","Lord Shiva (Jyotirlinga)","Seasonal (approx Apr/May - Oct/Nov): morning ~4:00 AM - 3:00 PM; evening ~5:00 PM - 9:00 PM","Morning abhishekam, evening aarti","Char Dham, high Himalaya. Closed in winter; registration required."));
  l.add(new Temple("Badrinath Temple","Badrinath","Uttarakhand","Lord Vishnu (Badri Narayan)","Seasonal (approx Apr/May - Nov): ~4:30 AM - 1:00 PM; ~4:00 PM - 9:00 PM","Maha abhishekam morning, evening aarti","Char Dham; closed in winter."));
  l.add(new Temple("Har Ki Pauri / Ganga Temple","Haridwar","Uttarakhand","Goddess Ganga","Ghat open all day; Ganga aarti at sunset (~6-7 PM, seasonal)","Ganga aarti at Brahma Kund every evening","Arrive early for aarti spot."));
  l.add(new Temple("Jagannath Temple","Puri","Odisha","Lord Jagannath, Balabhadra, Subhadra","~5:00 AM - 11:00 PM (approx, ritual breaks)","Mangala aarti early morning, bhog offerings, evening aarti","Char Dham; Rath Yatra famous. Non-Hindus traditionally not allowed inside."));
  l.add(new Temple("Lingaraj Temple","Bhubaneswar","Odisha","Lord Shiva (Harihara)","Morning ~5:00 AM - 12:30 PM; Evening ~3:30 PM - 9:00 PM (approx)","Morning / evening poojas","Kalinga architecture; Shivaratri special."));
  l.add(new Temple("Konark Sun Temple","Konark","Odisha","Surya (Sun God) - heritage site","Heritage monument: ~6:00 AM - 8:00 PM (ticketed, approx)","No regular pooja - UNESCO heritage monument","Chariot-shaped temple; visit as heritage, not active pooja temple."));
  l.add(new Temple("Dakshineswar Kali Temple","Kolkata","West Bengal","Goddess Kali (Bhavatarini)","Morning ~6:00 AM - 12:30 PM; Evening ~3:00 PM - 8:30 PM (approx)","Morning / evening aarti","Associated with Sri Ramakrishna."));
  l.add(new Temple("Kalighat Kali Temple","Kolkata","West Bengal","Goddess Kali","Morning ~5:00 AM - 2:00 PM; Evening ~5:00 PM - 10:30 PM (approx)","Morning / evening aarti","Shakti Peetham."));
  l.add(new Temple("Kamakhya Temple","Guwahati","Assam","Goddess Kamakhya","Morning ~8:00 AM - 1:00 PM; Evening ~2:30 PM - 5:30 PM (approx; queue tokens)","Morning / evening poojas; Ambubachi festival (temple closed then)","Shakti Peetham on Nilachal Hill."));
  l.add(new Temple("Vaishno Devi Temple","Katra","Jammu & Kashmir","Goddess Vaishno Devi","Bhawan darshan round the clock in batches (yatra registration required)","Morning / evening aarti at Bhawan (darshan paused briefly)","13 km trek / helicopter / ropeway options; RFID yatra card."));
  l.add(new Temple("Salasar Balaji Temple","Salasar","Rajasthan","Lord Hanuman (Balaji)","~4:00 AM - 10:00 PM (approx)","Mangala aarti early morning, evening aarti","Tuesdays / Saturdays and fairs crowded."));
  l.add(new Temple("Khatu Shyam Temple","Khatu","Rajasthan","Khatu Shyam (Barbarika)","Morning ~5:30 AM - 1:00 PM; Evening ~4:30 PM - 10:00 PM (approx)","Mangala aarti, shringar, evening aarti","Ekadasi and Phalgun fair very crowded."));
  l.add(new Temple("Eklingji Temple","Udaipur (Kailashpuri)","Rajasthan","Lord Shiva (Eklingji)","Morning ~4:30 AM - 7:00 AM, 10:30 AM - 1:30 PM; Evening ~5:00 PM - 7:30 PM (approx sessions)","Morning / evening aarti sessions","Mewar royal deity temple; session timings strict."));
  l.add(new Temple("Mahakaleshwar Temple","Ujjain","Madhya Pradesh","Lord Shiva (Jyotirlinga)","~4:00 AM - 11:00 PM (approx)","Bhasma aarti ~4 AM (booking required), other aartis through day","Bhasma aarti is the signature; book well ahead."));
  l.add(new Temple("Omkareshwar Temple","Omkareshwar","Madhya Pradesh","Lord Shiva (Jyotirlinga)","Morning ~5:00 AM - 12:30 PM; Evening ~4:00 PM - 9:00 PM (approx)","Morning / evening aarti","Island in Narmada shaped like Om."));
  l.add(new Temple("Akshardham Temple","Delhi","Delhi","Swaminarayan","~10:00 AM - 8:00 PM, closed Mondays (approx; exhibitions ticketed)","Morning / evening aarti at temple","No phones/cameras inside; water show evenings."));
  l.add(new Temple("Jhandewalan Hanuman Temple","Delhi (Karol Bagh)","Delhi","Lord Hanuman","Morning ~5:00 AM - 12:00 PM; Evening ~4:00 PM - 10:00 PM (approx)","Morning / evening aarti; Tuesday special","Giant Hanuman statue landmark."));
  l.add(new Temple("Jwalamukhi Temple","Jwalamukhi","Himachal Pradesh","Goddess Jwala (flame form)","Morning ~5:00 AM - 12:00 PM; Evening ~12:00 PM - 10:00 PM (approx)","Morning / evening aarti","Natural flames, no idol; Shakti Peetham."));
  l.add(new Temple("Chintpurni Temple","Chintpurni","Himachal Pradesh","Goddess Chintpurni","~4:00 AM - 11:00 PM (approx)","Morning / evening aarti","Shakti Peetham; Navratri fairs crowded."));
  l.add(new Temple("Golden Temple (Sri Harmandir Sahib)","Amritsar","Punjab","Sikh holy shrine (included for travellers)","Open round the clock","Kirtan through day; langar served all day","Not a Hindu temple, included respectfully for India travellers. Head cover required."));
  l.add(new Temple("Thiruparankundram Murugan Temple","Madurai","Tamil Nadu","Lord Murugan","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Arupadai Veedu; rock-cut temple."));
  l.add(new Temple("Swamimalai Murugan Temple","Swamimalai, Kumbakonam","Tamil Nadu","Lord Murugan","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Arupadai Veedu; Guru aspect of Murugan."));
  l.add(new Temple("Pazhamudircholai Murugan Temple","Madurai (Alagar Hills)","Tamil Nadu","Lord Murugan","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Arupadai Veedu in forested hills."));
  l.add(new Temple("Thiruthani Murugan Temple","Thiruttani","Tamil Nadu","Lord Murugan","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Arupadai Veedu hill temple."));
  l.add(new Temple("Jambukeswarar Temple","Thiruvanaikaval, Trichy","Tamil Nadu","Lord Shiva (Appu lingam)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Pancha Bhoota water sthalam."));
  l.add(new Temple("Srikalahasti Temple","Srikalahasti","Andhra Pradesh","Lord Shiva (Vayu lingam)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Pancha Bhoota air sthalam; Rahu-Ketu pooja famous."));
  l.add(new Temple("Varadaraja Perumal Temple","Kanchipuram","Tamil Nadu","Lord Vishnu (Varadaraja)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Divya Desam; Athi Varadar festival famous."));
  l.add(new Temple("Kailasanathar Temple","Kanchipuram","Tamil Nadu","Lord Shiva","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Pallava-era sandstone marvel."));
  l.add(new Temple("Adi Kumbeswarar Temple","Kumbakonam","Tamil Nadu","Lord Shiva","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Mahamaham festival temple."));
  l.add(new Temple("Sarangapani Temple","Kumbakonam","Tamil Nadu","Lord Vishnu (Sarangapani)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Divya Desam with chariot mandapam."));
  l.add(new Temple("Thyagaraja Temple","Thiruvarur","Tamil Nadu","Lord Shiva (Thyagaraja)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Huge temple tank and chariot."));
  l.add(new Temple("Vaitheeswaran Koil","Vaitheeswaran Koil","Tamil Nadu","Lord Shiva (Vaidyanatha)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Healing temple; Angaraka (Mars) sthalam."));
  l.add(new Temple("Thirukadaiyur Abirami Temple","Thirukadaiyur","Tamil Nadu","Goddess Abirami & Lord Shiva","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shashtiapthapoorthi (60th birthday) rituals famous."));
  l.add(new Temple("Garbharakshambika Temple","Thirukkarugavur","Tamil Nadu","Goddess Garbharakshambika","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Prayed to for safe pregnancy and childbirth."));
  l.add(new Temple("Oppiliappan Temple","Thirunageswaram, Kumbakonam","Tamil Nadu","Lord Vishnu (Oppiliappan)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Divya Desam; salt-free prasadam tradition."));
  l.add(new Temple("Nachiyar Koil","Nachiyar Koil, Kumbakonam","Tamil Nadu","Goddess Nachiyar & Lord Vishnu","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Divya Desam; stone Garuda famous."));
  l.add(new Temple("Thiruvellarai Pundarikakshan Temple","Thiruvellarai, Trichy","Tamil Nadu","Lord Vishnu","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Divya Desam, older than Srirangam tradition."));
  l.add(new Temple("Alagar Kovil (Kallazhagar)","Alagar Kovil, Madurai","Tamil Nadu","Lord Vishnu (Kallazhagar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Chithirai festival; hill temple."));
  l.add(new Temple("Koodal Azhagar Temple","Madurai","Tamil Nadu","Lord Vishnu (Koodal Azhagar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Divya Desam in Madurai city."));
  l.add(new Temple("Srivilliputhur Andal Temple","Srivilliputhur","Tamil Nadu","Goddess Andal & Lord Vishnu","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Divya Desam; tower is Tamil Nadu emblem inspiration."));
  l.add(new Temple("Nellaiappar Temple","Tirunelveli","Tamil Nadu","Lord Shiva & Goddess Kanthimathi","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Musical pillars; twin temple complex."));
  l.add(new Temple("Sankaranarayanar Temple","Sankarankovil","Tamil Nadu","Shiva-Vishnu combined form","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Adi Thapasu festival famous."));
  l.add(new Temple("Kutralanathar Temple","Courtallam","Tamil Nadu","Lord Shiva","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Near Courtallam falls; Chitra Sabha."));
  l.add(new Temple("Kanyakumari Bhagavathy Amman Temple","Kanyakumari","Tamil Nadu","Goddess Kanyakumari","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","At India's southern tip, sea confluence."));
  l.add(new Temple("Marudhamalai Murugan Temple","Coimbatore","Tamil Nadu","Lord Murugan","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Hill temple near Coimbatore."));
  l.add(new Temple("Perur Pateeswarar Temple","Perur, Coimbatore","Tamil Nadu","Lord Shiva","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Sculpture-rich Kongu region temple."));
  l.add(new Temple("Namakkal Anjaneyar Temple","Namakkal","Tamil Nadu","Lord Hanuman","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","18-ft Hanuman in open-air shrine."));
  l.add(new Temple("Pillayarpatti Karpaga Vinayagar Temple","Pillayarpatti","Tamil Nadu","Lord Ganesha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Rock-cut Vinayagar, Chettinad region."));
  l.add(new Temple("Thirukoshtiyur Sowmya Narayana Temple","Thirukoshtiyur","Tamil Nadu","Lord Vishnu","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ramanuja proclaimed mantra from gopuram here."));
  l.add(new Temple("Vadapalani Murugan Temple","Chennai (Vadapalani)","Tamil Nadu","Lord Murugan","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Popular Chennai Murugan temple."));
  l.add(new Temple("Parthasarathy Temple","Chennai (Triplicane)","Tamil Nadu","Lord Krishna (Parthasarathy)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Divya Desam by Marina beach."));
  l.add(new Temple("Marundeeswarar Temple","Chennai (Thiruvanmiyur)","Tamil Nadu","Lord Shiva","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ancient Shiva temple near ECR."));
  l.add(new Temple("Thiruverkadu Karumariamman Temple","Chennai (Thiruverkadu)","Tamil Nadu","Goddess Karumariamman","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Aadi festival draws large crowds."));
  l.add(new Temple("Ashtalakshmi Temple","Chennai (Besant Nagar)","Tamil Nadu","Goddess Lakshmi (8 forms)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Seashore temple at Elliot's Beach."));
  l.add(new Temple("Thirunallar Saneeswarar Temple","Thirunallar","Puducherry","Lord Shani (Saneeswarar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Navagraha Shani sthalam; Nala theertham."));
  l.add(new Temple("Manakula Vinayagar Temple","Puducherry","Puducherry","Lord Ganesha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Beloved Vinayagar near Promenade."));
  l.add(new Temple("Grishneshwar Temple","Ellora","Maharashtra","Lord Shiva (Jyotirlinga)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Near Ellora Caves; 12th Jyotirlinga."));
  l.add(new Temple("Vaidyanath Temple","Deoghar","Jharkhand","Lord Shiva (Jyotirlinga)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shravan Kanwar Yatra destination."));
  l.add(new Temple("Nageshwar Temple","Dwarka","Gujarat","Lord Shiva (Jyotirlinga)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Near Dwarka; giant Shiva statue."));
  l.add(new Temple("Tulja Bhavani Temple","Tuljapur","Maharashtra","Goddess Tulja Bhavani","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham; Kuldevi of Shivaji Maharaj family tradition."));
  l.add(new Temple("Jejuri Khandoba Temple","Jejuri","Maharashtra","Lord Khandoba (Martanda Bhairava)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Turmeric (bhandara) festival famous."));
  l.add(new Temple("Shani Shingnapur Temple","Shingnapur","Maharashtra","Lord Shani","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Village famously without doors tradition."));
  l.add(new Temple("Dagdusheth Halwai Ganpati Temple","Pune","Maharashtra","Lord Ganesha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Pune's most famous Ganpati; Ganesh festival hub."));
  l.add(new Temple("Ganpatipule Temple","Ganpatipule","Maharashtra","Lord Ganesha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Seashore Swayambhu Ganpati, Konkan."));
  l.add(new Temple("Mahalaxmi Temple","Mumbai","Maharashtra","Goddess Mahalakshmi","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham tradition; Navratri crowded."));
  l.add(new Temple("Kalaram Temple","Nashik","Maharashtra","Lord Rama","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Panchavati; black stone Rama idol."));
  l.add(new Temple("Dakor Ranchhodrai Temple","Dakor","Gujarat","Lord Krishna (Ranchhodrai)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Major Krishna pilgrimage in Gujarat."));
  l.add(new Temple("Pavagadh Mahakali Temple","Pavagadh","Gujarat","Goddess Mahakali","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham on hill; ropeway available."));
  l.add(new Temple("Salangpur Hanuman Temple","Salangpur","Gujarat","Lord Hanuman (Kashtabhanjan)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Saturday crowds; Swaminarayan tradition."));
  l.add(new Temple("Pushkar Brahma Temple","Pushkar","Rajasthan","Lord Brahma","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Rare Brahma temple by Pushkar lake."));
  l.add(new Temple("Shrinathji Temple","Nathdwara","Rajasthan","Lord Krishna (Shrinathji)","Darshan in sessions through the day (approx; breaks between)","Morning and evening poojas / aarti (approx)","Pushtimarg haveli; darshan in jhankis (sessions)."));
  l.add(new Temple("Karni Mata Temple","Deshnok, Bikaner","Rajasthan","Goddess Karni Mata","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Rat temple; rats considered sacred."));
  l.add(new Temple("Mehandipur Balaji Temple","Mehandipur","Rajasthan","Lord Hanuman (Balaji)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Famous for healing rituals; very crowded."));
  l.add(new Temple("Govind Dev Ji Temple","Jaipur","Rajasthan","Lord Krishna","Darshan in sessions through the day (approx; breaks between)","Morning and evening poojas / aarti (approx)","City Palace complex; aarti sessions popular."));
  l.add(new Temple("Harsiddhi Temple","Ujjain","Madhya Pradesh","Goddess Harsiddhi","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham near Mahakaleshwar."));
  l.add(new Temple("Pitambara Peeth","Datia","Madhya Pradesh","Goddess Baglamukhi","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Tantric peeth; yellow attire tradition."));
  l.add(new Temple("Ram Raja Temple","Orchha","Madhya Pradesh","Lord Rama (as King)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Rama worshipped as king of Orchha; guard of honour."));
  l.add(new Temple("Maihar Sharda Temple","Maihar","Madhya Pradesh","Goddess Sharda","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Hill temple; ropeway; Navratri crowded."));
  l.add(new Temple("Vindhyavasini Temple","Mirzapur (Vindhyachal)","Uttar Pradesh","Goddess Vindhyavasini","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham; Navratri massive crowds."));
  l.add(new Temple("Sankat Mochan Hanuman Temple","Varanasi","Uttar Pradesh","Lord Hanuman","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Tuesdays/Saturdays crowded."));
  l.add(new Temple("Hanuman Garhi","Ayodhya","Uttar Pradesh","Lord Hanuman","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Visited before Ram Mandir traditionally."));
  l.add(new Temple("Prem Mandir","Vrindavan","Uttar Pradesh","Radha Krishna","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Marble temple; evening light show."));
  l.add(new Temple("Barsana Radha Rani Temple","Barsana","Uttar Pradesh","Goddess Radha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Lathmar Holi famous."));
  l.add(new Temple("Yamunotri Temple","Yamunotri","Uttarakhand","Goddess Yamuna","Seasonal opening only - check official dates before planning","Morning and evening poojas / aarti (approx)","Char Dham; seasonal, trek from Janki Chatti."));
  l.add(new Temple("Gangotri Temple","Gangotri","Uttarakhand","Goddess Ganga","Seasonal opening only - check official dates before planning","Morning and evening poojas / aarti (approx)","Char Dham; seasonal."));
  l.add(new Temple("Tungnath Temple","Tungnath","Uttarakhand","Lord Shiva","Seasonal opening only - check official dates before planning","Morning and evening poojas / aarti (approx)","Highest Shiva temple; Panch Kedar; seasonal trek."));
  l.add(new Temple("Jageshwar Dham","Jageshwar","Uttarakhand","Lord Shiva","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Cluster of ancient stone temples in deodar forest."));
  l.add(new Temple("Mansa Devi Temple","Haridwar","Uttarakhand","Goddess Mansa Devi","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Hill temple; ropeway."));
  l.add(new Temple("Neelkanth Mahadev Temple","Rishikesh","Uttarakhand","Lord Shiva","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Forest temple above Rishikesh."));
  l.add(new Temple("Tara Tarini Temple","Ganjam","Odisha","Goddess Tara Tarini","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham on hill by Rushikulya river."));
  l.add(new Temple("Samaleswari Temple","Sambalpur","Odisha","Goddess Samaleswari","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Western Odisha's presiding goddess."));
  l.add(new Temple("Biraja Temple","Jajpur","Odisha","Goddess Biraja","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham tradition."));
  l.add(new Temple("Tarapith Tara Temple","Tarapith","West Bengal","Goddess Tara","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Mahapeeth; tantric tradition."));
  l.add(new Temple("Belur Math","Howrah (Belur)","West Bengal","Sri Ramakrishna Math","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Headquarters of Ramakrishna Math; serene Ganga bank."));
  l.add(new Temple("Tarakeshwar Temple","Tarakeshwar","West Bengal","Lord Shiva","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shravan Mondays crowded."));
  l.add(new Temple("Mayapur ISKCON Temple","Mayapur","West Bengal","Radha Madhava (Krishna)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","ISKCON headquarters; Chaitanya birthplace region."));
  l.add(new Temple("Vishnupad Temple","Gaya","Bihar","Lord Vishnu","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Pind daan rituals; footprint of Vishnu."));
  l.add(new Temple("Mahavir Mandir","Patna","Bihar","Lord Hanuman","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ram Navami crowds huge."));
  l.add(new Temple("Patan Devi Temple","Patna","Bihar","Goddess Patan Devi","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham tradition."));
  l.add(new Temple("Rajrappa Chinnamasta Temple","Rajrappa","Jharkhand","Goddess Chinnamasta","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham at river confluence."));
  l.add(new Temple("Tripura Sundari Temple","Udaipur","Tripura","Goddess Tripura Sundari","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham; Diwali fair famous."));
  l.add(new Temple("Umananda Temple","Guwahati (Peacock Island)","Assam","Lord Shiva","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Island temple in Brahmaputra; ferry access."));
  l.add(new Temple("Ahobilam Narasimha Temple","Ahobilam","Andhra Pradesh","Lord Narasimha (9 forms)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Nava Narasimha kshetram in Nallamala forest."));
  l.add(new Temple("Simhachalam Varaha Lakshmi Narasimha Temple","Visakhapatnam","Andhra Pradesh","Lord Varaha Narasimha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Chandanotsavam famous; sandalwood-covered deity."));
  l.add(new Temple("Annavaram Satyanarayana Temple","Annavaram","Andhra Pradesh","Lord Satyanarayana","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Vratham performed daily by devotees."));
  l.add(new Temple("Lepakshi Veerabhadra Temple","Lepakshi","Andhra Pradesh","Lord Veerabhadra","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Vijayanagara art; hanging pillar."));
  l.add(new Temple("Jogulamba Temple","Alampur","Telangana","Goddess Jogulamba","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham at Tungabhadra confluence."));
  l.add(new Temple("Basara Saraswati Temple","Basara","Telangana","Goddess Saraswati","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Aksharabhyasam for children famous."));
  l.add(new Temple("Bhadrachalam Sita Ramachandraswamy Temple","Bhadrachalam","Telangana","Lord Rama","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Godavari bank; Sri Rama Navami kalyanam."));
  l.add(new Temple("Chilkur Balaji Temple","Hyderabad (Chilkur)","Telangana","Lord Venkateswara","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Visa Balaji; 108 pradakshina tradition."));
  l.add(new Temple("Murudeshwar Shiva Temple","Murudeshwar","Karnataka","Lord Shiva","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Giant Shiva statue by Arabian Sea; gopuram lift."));
  l.add(new Temple("Gokarna Mahabaleshwar Temple","Gokarna","Karnataka","Lord Shiva (Atmalinga)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Dakshina Kashi; beach town."));
  l.add(new Temple("Sringeri Sharada Peetham","Sringeri","Karnataka","Goddess Sharada","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Adi Shankaracharya's first matha; Tunga river."));
  l.add(new Temple("Horanadu Annapoorneshwari Temple","Horanadu","Karnataka","Goddess Annapoorneshwari","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Free annadanam; Western Ghats."));
  l.add(new Temple("Kateel Durga Parameshwari Temple","Kateel","Karnataka","Goddess Durga","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Island temple in Nandini river."));
  l.add(new Temple("Hampi Virupaksha Temple","Hampi","Karnataka","Lord Shiva (Virupaksha)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","UNESCO Hampi; still-active temple."));
  l.add(new Temple("Melkote Cheluvanarayana Temple","Melkote","Karnataka","Lord Vishnu","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ramanuja tradition; Vairamudi festival."));
  l.add(new Temple("Nanjangud Srikanteshwara Temple","Nanjangud","Karnataka","Lord Shiva (Nanjundeshwara)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Dakshina Kashi on Kapila river."));
  l.add(new Temple("Chottanikkara Bhagavathy Temple","Chottanikkara","Kerala","Goddess Bhagavathy","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Famous for healing prayers."));
  l.add(new Temple("Kodungallur Bhagavathy Temple","Kodungallur","Kerala","Goddess Bhadrakali","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Bharani festival famous."));
  l.add(new Temple("Parassinikadavu Muthappan Temple","Parassinikadavu","Kerala","Lord Muthappan","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Theyyam ritual daily."));
  l.add(new Temple("Attukal Bhagavathy Temple","Thiruvananthapuram","Kerala","Goddess Bhagavathy","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Attukal Pongala - massive women's festival."));
  l.add(new Temple("Mannarasala Nagaraja Temple","Haripad","Kerala","Nagaraja (serpent deity)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Serpent worship grove temple."));
  l.add(new Temple("Aranmula Parthasarathy Temple","Aranmula","Kerala","Lord Krishna (Parthasarathy)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Aranmula boat race; metal mirror fame."));
  l.add(new Temple("Brajeshwari Temple","Kangra","Himachal Pradesh","Goddess Brajeshwari","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham tradition."));
  l.add(new Temple("Chamunda Devi Temple","Chamunda, Kangra","Himachal Pradesh","Goddess Chamunda","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ban Ganga bank."));
  l.add(new Temple("Hidimba Devi Temple","Manali","Himachal Pradesh","Goddess Hidimba","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Cedar forest pagoda temple."));
  l.add(new Temple("Jakhoo Hanuman Temple","Shimla","Himachal Pradesh","Lord Hanuman","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Hilltop giant Hanuman; monkeys around."));
  l.add(new Temple("Mansa Devi Temple","Panchkula","Haryana","Goddess Mansa Devi","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Navratri crowded; near Chandigarh."));
  l.add(new Temple("Sheetla Mata Temple","Gurugram","Haryana","Goddess Sheetla","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Monday crowds."));
  l.add(new Temple("Durgiana Temple","Amritsar","Punjab","Goddess Durga","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Silver temple by holy tank."));
  l.add(new Temple("Danteshwari Temple","Dantewada","Chhattisgarh","Goddess Danteshwari","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham; Bastar Dussehra."));
  l.add(new Temple("Bamleshwari Temple","Dongargarh","Chhattisgarh","Goddess Bamleshwari","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Hill temple; ropeway; Navratri crowded."));
  l.add(new Temple("Shantadurga Temple","Kavlem, Ponda","Goa","Goddess Shantadurga","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Goan temple architecture; Jatra festival."));
  l.add(new Temple("Mangeshi Temple","Mangeshi, Ponda","Goa","Lord Shiva (Mangesh)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Famous Goan Shiva temple."));
  l.add(new Temple("Amarnath Cave Temple","Pahalgam route","Jammu & Kashmir","Lord Shiva (ice lingam)","Seasonal opening only - check official dates before planning","Morning and evening poojas / aarti (approx)","Seasonal yatra only (approx Jul-Aug); registration mandatory."));
  l.add(new Temple("Kheer Bhawani Temple","Tulmul, Ganderbal","Jammu & Kashmir","Goddess Ragnya Devi","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Sacred spring changes colour tradition."));
  l.add(new Temple("Raghunath Temple","Jammu","Jammu & Kashmir","Lord Rama","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Large temple complex in Jammu city."));
  l.add(new Temple("Kalkaji Temple","Delhi","Delhi","Goddess Kalika","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Navratri crowded."));
  l.add(new Temple("Chhatarpur Temple","Delhi","Delhi","Goddess Katyayani","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Large South Delhi temple complex."));
  l.add(new Temple("Laxminarayan Temple (Birla Mandir)","Delhi","Delhi","Lord Vishnu & Goddess Lakshmi","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Connaught Place landmark."));
  // v1.3 group temples: Navagraha, Pancharama, Ashta Vinayak, Sapta Vidanga additions
  l.add(new Temple("Suryanar Koil","Suryanar Koil, Kumbakonam","Tamil Nadu","Lord Shiva (Suryanarayana) & Surya","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Navagraha Surya sthalam; only TN Navagraha temple with Surya as main graha deity."));
  l.add(new Temple("Thingalur Chandran Temple (Kailasanathar)","Thingalur, Thanjavur","Tamil Nadu","Lord Shiva & Chandra (Moon)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Navagraha Chandra sthalam."));
  l.add(new Temple("Thiruvengadu Swetharanyeswarar Temple","Thiruvengadu, Mayiladuthurai","Tamil Nadu","Lord Shiva & Budhan (Mercury)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Navagraha Budhan sthalam."));
  l.add(new Temple("Alangudi Apatsahayeswarar Temple","Alangudi, Thiruvarur","Tamil Nadu","Lord Shiva & Guru (Jupiter)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Navagraha Guru sthalam; Guru peyarchi famous."));
  l.add(new Temple("Kanjanur Agniswarar Temple","Kanjanur, Kumbakonam","Tamil Nadu","Lord Shiva & Sukran (Venus)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Navagraha Sukran sthalam."));
  l.add(new Temple("Thirunageswaram Naganathar Temple","Thirunageswaram, Kumbakonam","Tamil Nadu","Lord Shiva & Rahu","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Navagraha Rahu sthalam; milk abhishekam turning blue tradition."));
  l.add(new Temple("Keezhperumpallam Naganathar Temple","Keezhperumpallam, Mayiladuthurai","Tamil Nadu","Lord Shiva & Kethu","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Navagraha Kethu sthalam."));
  l.add(new Temple("Amaravati Amareswara Temple","Amaravati","Andhra Pradesh","Lord Shiva (Amareswara)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Pancharama Kshetra on Krishna river bank."));
  l.add(new Temple("Draksharamam Bhimeswara Temple","Draksharamam","Andhra Pradesh","Lord Shiva (Bhimeswara)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Pancharama Kshetra; Daksha yagna legend."));
  l.add(new Temple("Palakollu Ksheera Ramalingeswara Temple","Palakollu","Andhra Pradesh","Lord Shiva (Ksheera Ramalingeswara)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Pancharama Kshetra."));
  l.add(new Temple("Bhimavaram Somarama Temple","Bhimavaram","Andhra Pradesh","Lord Shiva (Somarama)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Pancharama Kshetra."));
  l.add(new Temple("Samalkot Kumararama Temple","Samalkot","Andhra Pradesh","Lord Shiva (Kumararama)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Pancharama Kshetra."));
  l.add(new Temple("Morgaon Mayureshwar Temple","Morgaon","Maharashtra","Lord Ganesha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ashta Vinayak; considered the foremost, peacock vahana legend."));
  l.add(new Temple("Siddhatek Siddhivinayak Temple","Siddhatek","Maharashtra","Lord Ganesha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ashta Vinayak on Bhima river bank."));
  l.add(new Temple("Pali Ballaleshwar Temple","Pali","Maharashtra","Lord Ganesha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ashta Vinayak; Ballala devotee legend."));
  l.add(new Temple("Mahad Varadvinayak Temple","Mahad","Maharashtra","Lord Ganesha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ashta Vinayak near Khopoli."));
  l.add(new Temple("Theur Chintamani Temple","Theur, Pune","Maharashtra","Lord Ganesha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ashta Vinayak; Chintamani form."));
  l.add(new Temple("Lenyadri Girijatmaj Temple","Lenyadri, Junnar","Maharashtra","Lord Ganesha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ashta Vinayak in Buddhist-era caves; hill climb."));
  l.add(new Temple("Ozar Vighnahar Temple","Ozar, Junnar","Maharashtra","Lord Ganesha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ashta Vinayak; Vighnahar, remover of obstacles."));
  l.add(new Temple("Ranjangaon Mahaganapati Temple","Ranjangaon, Pune","Maharashtra","Lord Ganesha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ashta Vinayak; Mahaganapati form."));
  l.add(new Temple("Thirukkuvalai Brahmapureeswarar Temple","Thirukkuvalai","Tamil Nadu","Lord Shiva (Thyagaraja)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Sapta Vidanga Thyagaraja temple."));
  l.add(new Temple("Nagapattinam Kayarohanaswamy Temple","Nagapattinam","Tamil Nadu","Lord Shiva (Thyagaraja)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Sapta Vidanga Thyagaraja temple."));
  l.add(new Temple("Thirukarayil Kannayiranathar Temple","Thirukarayil","Tamil Nadu","Lord Shiva (Thyagaraja)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Sapta Vidanga Thyagaraja temple."));
  l.add(new Temple("Thiruvaimur Vaimurnathar Temple","Thiruvaimur","Tamil Nadu","Lord Shiva (Thyagaraja)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Sapta Vidanga Thyagaraja temple."));
  l.add(new Temple("Vedaranyam Vedaranyeswarar Temple","Vedaranyam","Tamil Nadu","Lord Shiva (Thyagaraja)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Sapta Vidanga Thyagaraja temple (Thirumaraikadu); seashore town."));
  // v2.5 Chennai local temples
  l.add(new Temple("Thyagaraja Temple","Chennai (Thiruvottiyur)","Tamil Nadu","Lord Shiva (Thyagaraja) & Goddess Vadivudai Amman","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ancient Paadal Petra sthalam by the sea; Magizham tree and Thyagaraja festivals famous."));
  l.add(new Temple("Kalikambal Temple","Chennai (George Town)","Tamil Nadu","Goddess Kalikambal (Kamakshi)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Historic George Town Amman temple; Chhatrapati Shivaji is said to have worshipped here."));
  l.add(new Temple("Kandaswamy Temple (Kandhakottam)","Chennai (George Town)","Tamil Nadu","Lord Murugan (Kandaswamy)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Beloved Murugan temple in George Town; Kandha Sashti Soorasamharam draws crowds."));
  l.add(new Temple("Kachaleeswarar Temple","Chennai (George Town)","Tamil Nadu","Lord Shiva (Kachaleeswarar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Old Shiva temple in the heart of George Town, near Mint Street."));
  l.add(new Temple("Kundrathur Murugan Temple","Kundrathur, Chennai","Tamil Nadu","Lord Murugan","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Hillock Murugan temple west of Chennai; Sekkizhar birthplace tradition."));
  l.add(new Temple("Mangadu Kamakshi Amman Temple","Mangadu, Chennai","Tamil Nadu","Goddess Kamakshi","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Famous Amman temple west of Chennai; ardha-meru yantra tradition."));
  l.add(new Temple("Thirumazhisai Jagannatha Perumal Temple","Thirumazhisai, Chennai","Tamil Nadu","Lord Vishnu (Jagannatha)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ancient Perumal temple on the Chennai-Bengaluru highway side; Thirumazhisai Alvar birthplace."));
  l.add(new Temple("Masillamaneeswarar Temple","Thirumullaivoyal, Chennai (Avadi side)","Tamil Nadu","Lord Shiva (Masillamaneeswarar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Paadal Petra sthalam near Avadi; Kodiyidai Amman shrine."));
  l.add(new Temple("Ramanatheswarar Temple","Chennai (Porur)","Tamil Nadu","Lord Shiva (Ramanatheswarar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ancient Porur Shiva temple by Porur lake; Pradosham special."));
  l.add(new Temple("Sundareswarar Temple","Kovur, Chennai","Tamil Nadu","Lord Shiva (Sundareswarar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Historic temple near Porur associated with Thyagaraja saint tradition."));
  l.add(new Temple("Agastheeswarar Temple","Chennai (Nungambakkam)","Tamil Nadu","Lord Shiva (Agastheeswarar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Old neighbourhood Shiva temple in Nungambakkam; Pradosham crowds."));
  l.add(new Temple("Mundakakanni Amman Temple","Chennai (Mylapore)","Tamil Nadu","Goddess Mundakakanni Amman","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Popular Mylapore Amman temple; Aadi festival and Sunday crowds."));
  l.add(new Temple("Velleeswarar Temple","Chennai (Mylapore)","Tamil Nadu","Lord Shiva (Velleeswarar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ancient Mylapore Shiva temple, a short walk from Kapaleeshwarar."));
  l.add(new Temple("Besant Nagar Murugan Temple","Chennai (Besant Nagar)","Tamil Nadu","Lord Murugan","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Modern Murugan temple near Elliot's Beach with shrines modelled on the six abodes."));
  l.add(new Temple("Dandeeswarar Temple","Chennai (Velachery)","Tamil Nadu","Lord Shiva (Dandeeswarar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ancient Velachery Shiva temple; Yama worship tradition."));
  l.add(new Temple("Karaneeswarar Temple","Chennai (Saidapet)","Tamil Nadu","Lord Shiva (Karaneeswarar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Historic Saidapet Shiva temple near the Adyar river."));
  l.add(new Temple("Gangadeeswarar Temple","Chennai (Purasawalkam)","Tamil Nadu","Lord Shiva (Gangadeeswarar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Well-known Purasawalkam Shiva temple; Panguni and Pradosham special."));
  l.add(new Temple("Agastheeswarar Temple","Chennai (Villivakkam)","Tamil Nadu","Lord Shiva (Agastheeswarar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ancient Villivakkam Shiva temple; Agastya worship tradition."));
  l.add(new Temple("Anna Nagar Ayyappa Temple","Chennai (Anna Nagar)","Tamil Nadu","Lord Ayyappa","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Popular Ayyappa temple; Mandala season bhajans and irumudi crowds."));
  l.add(new Temple("Kurungaleeswarar Temple","Chennai (Koyambedu)","Tamil Nadu","Lord Shiva (Kurungaleeswarar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ancient Koyambedu Shiva temple near the market and bus terminus."));
  l.add(new Temple("Thiruporur Murugan Temple","Thiruporur, Chengalpattu","Tamil Nadu","Lord Murugan","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Famous Murugan temple on the OMR-Chengalpattu side; Kandha Sashti special."));
  l.add(new Temple("Vedagiriswarar Temple","Thirukazhukundram, Chengalpattu","Tamil Nadu","Lord Shiva (Vedagiriswarar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Hill temple of the sacred eagles; climb in the morning, mind the monkeys."));
  l.add(new Temple("Pataladri Narasimha Temple","Singaperumal Koil, Chengalpattu","Tamil Nadu","Lord Narasimha (Pataladri)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Rock-cut Narasimha temple on the Chennai-Chengalpattu highway."));
  l.add(new Temple("Eri Katha Ramar Temple","Madurantakam, Chengalpattu","Tamil Nadu","Lord Rama (Eri Katha Ramar)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Rama temple that legend says protected the town's lake bund in floods."));
  l.add(new Temple("Adikesava Perumal Temple","Sriperumbudur, Kanchipuram","Tamil Nadu","Lord Vishnu (Adikesava) & Ramanuja","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ramanuja birthplace temple west of Chennai; Chithirai festival famous."));
  l.add(new Temple("Shore Temple","Mahabalipuram, Chengalpattu","Tamil Nadu","Lord Shiva - heritage site","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","UNESCO Pallava shore temple by the sea; visit as heritage, limited active pooja."));
  // v2.5 Shakti Peethams: remaining Tantra Chudamani 51 not already in app
  l.add(new Temple("Hinglaj Mata Temple","Hinglaj, Balochistan","Pakistan","Goddess Hinglaj Mata (Kottari)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #1 (Hinglaj): crown of Sati's head. Remote desert pilgrimage; access for Indian citizens is very restricted - check current rules."));
  l.add(new Temple("Naina Devi Temple","Naina Devi, Bilaspur","Himachal Pradesh","Goddess Naina Devi (Mahishamardini)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #2 (Sharkarare): eyes of Sati. The older claim is near Karachi, Pakistan; pilgrims in India visit Naina Devi hill. Ropeway available."));
  l.add(new Temple("Sugandha Shakti Peeth Temple","Shikarpur, Barisal","Bangladesh","Goddess Sunanda","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #3 (Sugandha): nose of Sati, by the Sugandha river."));
  l.add(new Temple("Devi Talab Temple","Jalandhar","Punjab","Goddess Tripuramalini","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #6 (Jalandhar): left breast of Sati, by the Devi Talab tank."));
  l.add(new Temple("Guhyeshwari Temple","Kathmandu","Nepal","Goddess Guhyeshwari (Mahamaya)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #8 (Nepal): both knees of Sati, near Pashupatinath."));
  l.add(new Temple("Manasarovar Shakti Peeth","Lake Manasarovar, Tibet","China (Tibet)","Goddess Dakshayani","Seasonal opening only - check official dates before planning","Morning and evening poojas / aarti (approx)","Shakti Peetham #9 (Manas): right hand of Sati. Seasonal yatra only with permits - check official routes."));
  l.add(new Temple("Bahula Temple","Ketugram, Purba Bardhaman","West Bengal","Goddess Bahula","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #12 (Bahula): left arm of Sati."));
  l.add(new Temple("Mangal Chandika Temple","Kogram, Purba Bardhaman","West Bengal","Goddess Mangal Chandika","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #13 (Ujani): right wrist of Sati."));
  l.add(new Temple("Chandranath Temple","Chandranath Hill, Sitakunda","Bangladesh","Goddess Bhavani","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #15 (Chattal): right arm of Sati; hill climb."));
  l.add(new Temple("Bhramari Devi Temple","Boda, Jalpaiguri","West Bengal","Goddess Bhramari","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #16 (Trisrota): left foot of Sati, near the Teesta."));
  l.add(new Temple("Yugadya Temple","Kshirgram, Purba Bardhaman","West Bengal","Goddess Yugadya (Bhutadhatri)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #18 (Jugadya): big toe of Sati's right foot; Kshir Dighi tank."));
  l.add(new Temple("Alopi Devi Temple","Prayagraj","Uttar Pradesh","Goddess Lalita (Alopi Devi)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #20 (Prayag): fingers of Sati; no idol, a wooden cradle is worshipped."));
  l.add(new Temple("Nartiang Durga Temple","Nartiang, Jaintia Hills","Meghalaya","Goddess Jayanti","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #21 (Jayanti): left thigh of Sati. Also claimed at Sylhet, Bangladesh."));
  l.add(new Temple("Kiriteshwari Temple","Kiritkona, Murshidabad","West Bengal","Goddess Vimala (Kiriteshwari)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #22 (Kirit): crown of Sati."));
  l.add(new Temple("Vishalakshi Temple","Varanasi","Uttar Pradesh","Goddess Vishalakshi","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #23 (Manikarnika): earring of Sati, in the lanes near Kashi Vishwanath."));
  l.add(new Temple("Kurukshetra Bhadrakali Temple","Thanesar, Kurukshetra","Haryana","Goddess Bhadrakali (Savitri)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #25 (Kurukshetra): ankle of Sati."));
  l.add(new Temple("Gayatri Temple","Pushkar","Rajasthan","Goddess Gayatri","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #26 (Manibandh): wrists/bracelets of Sati, on Gayatri hill by Pushkar lake."));
  l.add(new Temple("Shri Shail Shakti Peeth","Jainpur, Sylhet","Bangladesh","Goddess Mahalakshmi","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #27 (Shri Shail): neck of Sati. Identification is traditional; verify locally before visiting."));
  l.add(new Temple("Kankalitala Temple","Kankalitala, Birbhum","West Bengal","Goddess Devagarbha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #28 (Kanchi): waist bone of Sati, by the Kopai river. Not Kanchipuram."));
  l.add(new Temple("Amarkantak Kali Temple","Amarkantak","Madhya Pradesh","Goddess Kali","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #29 (Kalmadhav): left buttock of Sati, near the Narmada origin."));
  l.add(new Temple("Narmada Udgam Temple","Amarkantak","Madhya Pradesh","Goddess Narmada","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #30 (Shondesh): right buttock of Sati, at the Narmada source kund."));
  l.add(new Temple("Ramgiri Shakti Peeth","Chitrakoot","Madhya Pradesh","Goddess Shivani","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #31 (Ramgiri): right breast of Sati. Also claimed by Maihar Sharada temple."));
  l.add(new Temple("Katyayani Temple","Vrindavan","Uttar Pradesh","Goddess Uma (Katyayani)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #32 (Vrindavan): locks of Sati's hair."));
  l.add(new Temple("Varahi Temple","Devidhura, Champawat","Uttarakhand","Goddess Varahi","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #34 (Panchsagar): lower teeth of Sati. Site is disputed; Devidhura is a visited claim."));
  l.add(new Temple("Bhabanipur Shakti Peeth","Bhabanipur, Bogura","Bangladesh","Goddess Aparna","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #35 (Karatoya): left anklet of Sati, by the Karatoya river."));
  l.add(new Temple("Bargabhima Temple","Tamluk, Purba Medinipur","West Bengal","Goddess Kapalini (Bargabhima)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #37 (Vibhash): left ankle of Sati."));
  l.add(new Temple("Panchavati Bhadrakali Temple","Panchavati, Nashik","Maharashtra","Goddess Bhramari (Bhadrakali)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #40 (Janasthan): chin of Sati. Also claimed at Saptashrungi, Vani."));
  l.add(new Temple("Vishweshwari Temple","Rajahmundry","Andhra Pradesh","Goddess Rakini (Vishweshwari)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #41 (Sarvashaila): cheeks of Sati, by the Godavari."));
  l.add(new Temple("Ambika Temple","Bairat (Viratnagar)","Rajasthan","Goddess Ambika","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #42 (Virat): toes of Sati's left foot."));
  l.add(new Temple("Ratnavali Temple","Khanakul, Hooghly","West Bengal","Goddess Kumari","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #43 (Ratnavali): right shoulder of Sati."));
  l.add(new Temple("Janaki Temple","Janakpur","Nepal","Goddess Uma (Janaki)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #44 (Mithila): left shoulder of Sati. Also claimed in Bihar."));
  l.add(new Temple("Nalateshwari Temple","Nalhati, Birbhum","West Bengal","Goddess Kalika (Nalateshwari)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #45 (Nalhati): windpipe (nala) of Sati."));
  l.add(new Temple("Bakreshwar Temple","Bakreshwar, Birbhum","West Bengal","Goddess Mahishamardini","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #47 (Vakreshwar): between the eyebrows of Sati; hot springs nearby."));
  l.add(new Temple("Jessoreshwari Temple","Ishwaripur, Satkhira","Bangladesh","Goddess Yashoreshwari","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #48 (Yashor): palms and soles of Sati."));
  l.add(new Temple("Phullara Temple","Labhpur, Birbhum","West Bengal","Goddess Phullara","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #49 (Attahas): lower lip of Sati."));
  l.add(new Temple("Nandini Temple","Sainthia, Birbhum","West Bengal","Goddess Nandini","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #50 (Nandipur): necklace of Sati."));
  l.add(new Temple("Nagapooshani Amman Temple","Nainativu, Jaffna","Sri Lanka","Goddess Indrakshi (Nagapooshani)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Shakti Peetham #51 (Lanka): anklet of Sati. Also claimed at Koneswaram, Trincomalee. Ferry to Nainativu island."));
  // v2.6 Karnataka batch (daily temple batch, 2026-12-21): 36 temples
  l.add(new Temple("Bull Temple (Dodda Basavana Gudi)","Bengaluru (Basavanagudi)","Karnataka","Lord Nandi (Basava)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Monolithic Nandi carved from a single granite boulder; groundnut festival (Kadalekai Parishe) famous."));
  l.add(new Temple("ISKCON Sri Radha Krishna Temple","Bengaluru (Rajajinagar)","Karnataka","Sri Radha Krishna","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Large ISKCON temple on Hare Krishna Hill; Sunday crowds and festival days very busy."));
  l.add(new Temple("Banashankari Amma Temple","Bengaluru (Banashankari)","Karnataka","Goddess Banashankari (Shakambhari)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","One of Bengaluru's oldest goddess temples; Tuesdays, Fridays and Sundays crowded."));
  l.add(new Temple("Gavi Gangadhareshwara Temple","Bengaluru (Gavipuram)","Karnataka","Lord Shiva (Gangadhareshwara)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Cave temple; on Makara Sankranti the sun's rays are said to fall on the lingam."));
  l.add(new Temple("Someshwara Temple","Bengaluru (Ulsoor)","Karnataka","Lord Shiva (Someshwara)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Chola-era Shiva temple in Ulsoor, among Bengaluru's oldest; Maha Shivaratri special."));
  l.add(new Temple("Srirangapatna Ranganathaswamy Temple","Srirangapatna","Karnataka","Lord Vishnu (Ranganatha)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Island town on the Kaveri; one of the Pancharanga Kshetrams along the river."));
  l.add(new Temple("Somnathapura Keshava Temple","Somnathapura","Karnataka","Lord Vishnu (Keshava) - heritage site","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Hoysala masterpiece near Mysuru; heritage monument, visit for sculpture - no regular darshan rush."));
  l.add(new Temple("Talakadu Vaidyanatheshwara Temple","Talakadu","Karnataka","Lord Shiva (Vaidyanatheshwara)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Sand-buried temple town on the Kaveri; Panchalinga darshana held periodically."));
  l.add(new Temple("Himavad Gopalaswamy Temple","Gundlupet","Karnataka","Lord Krishna (Gopalaswamy)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Hill temple inside Bandipur forest; entry timings restricted by forest rules - check before going."));
  l.add(new Temple("Male Mahadeshwara Temple","Male Mahadeshwara Hills","Karnataka","Lord Shiva (Mahadeshwara)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Major Shaivite pilgrimage in the MM Hills forest; festival days draw lakhs."));
  l.add(new Temple("Belur Chennakeshava Temple","Belur","Karnataka","Lord Vishnu (Chennakeshava)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Hoysala capital temple with famed bracket-figure sculptures; still an active temple."));
  l.add(new Temple("Halebidu Hoysaleswara Temple","Halebidu","Karnataka","Lord Shiva (Hoysaleswara)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Twin Shiva shrines covered in Hoysala carving; pair with Belur on the same trip."));
  l.add(new Temple("Devarayanadurga Yoga Lakshmi Narasimha Temple","Devarayanadurga","Karnataka","Lord Narasimha (Yoga Lakshmi Narasimha)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Hill temple near Tumakuru with Bhoga Narasimha shrine at the foothill."));
  l.add(new Temple("Goravanahalli Mahalakshmi Temple","Goravanahalli","Karnataka","Goddess Mahalakshmi","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Popular Lakshmi temple near Koratagere; Fridays very crowded."));
  l.add(new Temple("Shivagange Gangadhareshwara Temple","Shivagange","Karnataka","Lord Shiva (Gangadhareshwara)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Hill shaped like a Shiva lingam; climb for Honnadevi shrine and spring."));
  l.add(new Temple("Ghati Subramanya Temple","Ghati","Karnataka","Lord Subramanya & Lord Narasimha","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Subramanya and Narasimha share one sanctum, a rare combination; near Doddaballapur."));
  l.add(new Temple("Bhoga Nandeeshwara Temple","Nandi Village","Karnataka","Lord Shiva (Bhoga Nandeeshwara)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ancient temple complex at the foot of Nandi Hills with Arunachaleswara twin shrine."));
  l.add(new Temple("Kolar Someshwara Temple","Kolar","Karnataka","Lord Shiva (Someshwara)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Vijayanagara-era temple with a tall gopuram; pair with Kolaramma temple nearby."));
  l.add(new Temple("Kurudumale Maha Ganapathi Temple","Kurudumale","Karnataka","Lord Ganesha (Maha Ganapathi)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Huge Saligrama stone Ganapathi near Mulbagal; Someshwara temple next door."));
  l.add(new Temple("Mangaladevi Temple","Mangaluru","Karnataka","Goddess Mangaladevi","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","The goddess Mangaluru is named after; Navratri special."));
  l.add(new Temple("Kadri Sri Manjunatha Temple","Mangaluru (Kadri)","Karnataka","Lord Shiva (Manjunatha)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Ancient temple with bronze Lokeshwara idol and hilltop Jogimutt nearby."));
  l.add(new Temple("Polali Sri Rajarajeshwari Temple","Polali","Karnataka","Goddess Rajarajeshwari","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","On the Phalguni river near Mangaluru; famed clay idol and annual chariot festival."));
  l.add(new Temple("Anegudde Sri Vinayaka Temple","Anegudde","Karnataka","Lord Ganesha (Vinayaka)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Coastal Ganapathi kshetra near Kundapura; Sankashti days crowded."));
  l.add(new Temple("Idagunji Sri Mahaganapati Temple","Idagunji","Karnataka","Lord Ganesha (Mahaganapati)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","One of coastal Karnataka's most visited Ganapathi temples, near Honnavar."));
  l.add(new Temple("Sirsi Sri Marikamba Temple","Sirsi","Karnataka","Goddess Marikamba","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Malnad's presiding goddess; the biennial Marikamba Jatre draws lakhs."));
  l.add(new Temple("Banavasi Madhukeshwara Temple","Banavasi","Karnataka","Lord Shiva (Madhukeshwara)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Kadamba-era capital on the Varada river; honey-coloured lingam tradition."));
  l.add(new Temple("Sigandur Chowdeshwari Temple","Sigandur","Karnataka","Goddess Chowdeshwari","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Reached by launch across the Sharavathi backwaters near Sagar; check ferry timings."));
  l.add(new Temple("Kalasa Sri Kalaseshwara Temple","Kalasa","Karnataka","Lord Shiva (Kalaseshwara)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","On the Bhadra river near Horanadu; pair with Horanadu Annapoorneshwari."));
  l.add(new Temple("Talacauvery Temple","Talacauvery","Karnataka","Goddess Kaveri","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Origin of the Kaveri river on Brahmagiri hill, Kodagu; Tula Sankramana special."));
  l.add(new Temple("Bhagamandala Sri Bhagandeshwara Temple","Bhagamandala","Karnataka","Lord Shiva (Bhagandeshwara)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Triveni sangama of Kaveri, Kannike and Sujyothi in Kodagu."));
  l.add(new Temple("Hampi Vittala Temple","Hampi","Karnataka","Lord Vittala (Vishnu) - heritage site","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Stone chariot and musical pillars; UNESCO heritage monument, no regular pooja."));
  l.add(new Temple("Anjanadri Hanuman Temple","Anegundi","Karnataka","Lord Hanuman","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Hill believed to be Hanuman's birthplace (Kishkindha) across the river from Hampi; steps climb."));
  l.add(new Temple("Badami Banashankari Temple","Badami","Karnataka","Goddess Banashankari (Shakambhari)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","At Cholachagudda near Badami's cave temples; Banashankari jatre in winter."));
  l.add(new Temple("Kudalasangama Sangamanatha Temple","Kudalasangama","Karnataka","Lord Shiva (Sangamanatha)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Where Krishna and Malaprabha rivers meet; Basavanna's samadhi here."));
  l.add(new Temple("Saundatti Yellamma Temple","Saundatti","Karnataka","Goddess Yellamma (Renuka)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Major Renuka pilgrimage on Yellammagudda hill; full-moon days crowded."));
  l.add(new Temple("Sharana Basaveshwara Temple","Kalaburagi","Karnataka","Sharana Basaveshwara (saint)","Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)","Morning and evening poojas / aarti (approx)","Samadhi temple of the 18th-century saint in Kalaburagi; annual jatre famous."));
  // Arupadai Veedu: the six abodes of Lord Murugan
  tagArupadai(l,"Thiruparankundram",9.8719,78.0700);
  tagArupadai(l,"Tiruchendur Murugan",8.4958,78.1286);
  tagArupadai(l,"Palani Murugan",10.4393,77.5183);
  tagArupadai(l,"Swamimalai Murugan",10.9605,79.3283);
  tagArupadai(l,"Thiruthani Murugan",13.1753,79.6048);
  tagArupadai(l,"Pazhamudircholai Murugan",10.0833,78.2167);
  // 108 Divya Desams: tag overlaps, append the rest (incl. 2 celestial)
  DivyaDesamData.mergeInto(l);

  // ---- v1.3 temple groups (collections) ----
  // Navagraha temples of Tamil Nadu (9), tagged with graha
  tag(l,"Suryanar Koil","Navagraha - Surya (Sun)");
  tag(l,"Thingalur Chandran","Navagraha - Chandra (Moon)");
  tag(l,"Vaitheeswaran Koil","Navagraha - Angaraka (Mars)");
  tag(l,"Thiruvengadu Swetharanyeswarar","Navagraha - Budhan (Mercury)");
  tag(l,"Alangudi Apatsahayeswarar","Navagraha - Guru (Jupiter)");
  tag(l,"Kanjanur Agniswarar","Navagraha - Sukran (Venus)");
  tag(l,"Thirunallar Saneeswarar","Navagraha - Sani (Saturn)");
  tag(l,"Thirunageswaram Naganathar","Navagraha - Rahu");
  tag(l,"Keezhperumpallam Naganathar","Navagraha - Kethu");
  // Pancha Bhoota Sthalams (5 elements)
  tag(l,"Ekambareswarar Temple","Pancha Bhoota - Earth (Prithvi)");
  tag(l,"Jambukeswarar Temple","Pancha Bhoota - Water (Appu)");
  tag(l,"Arunachaleswarar Temple","Pancha Bhoota - Fire (Agni)");
  tag(l,"Srikalahasti Temple","Pancha Bhoota - Air (Vayu)");
  tag(l,"Nataraja Temple","Pancha Bhoota - Space (Akasha)");
  // Sapta Puri (7 sacred cities), representative temple each
  tag(l,"Ram Mandir","Sapta Puri - Ayodhya");
  tag(l,"Krishna Janmabhoomi Temple","Sapta Puri - Mathura");
  tag(l,"Har Ki Pauri","Sapta Puri - Haridwar");
  tag(l,"Kashi Vishwanath Temple","Sapta Puri - Kashi (Varanasi)");
  tag(l,"Kamakshi Amman Temple","Sapta Puri - Kanchipuram");
  tag(l,"Mahakaleshwar Temple","Sapta Puri - Ujjain");
  tag(l,"Dwarkadhish Temple","Sapta Puri - Dwarka");
  // Char Dham (4)
  tag(l,"Badrinath Temple","Char Dham - Badrinath");
  tag(l,"Dwarkadhish Temple","Char Dham - Dwarka");
  tag(l,"Jagannath Temple","Char Dham - Puri");
  tag(l,"Ramanathaswamy Temple","Char Dham - Rameswaram");
  // Jyotirlingas (12)
  for(String n:new String[]{"Somnath Temple","Mallikarjuna Temple","Mahakaleshwar Temple","Omkareshwar Temple",
      "Kedarnath Temple","Bhimashankar Temple","Kashi Vishwanath Temple","Trimbakeshwar Temple",
      "Vaidyanath Temple","Nageshwar Temple","Ramanathaswamy Temple","Grishneshwar Temple"})
      tag(l,n,"Jyotirlinga");
  // Shakti Peethams: complete Tantra Chudamani 51 (see docs/DATA_SOURCES.md).
  // Other famous Devi temples (Kolhapur, Tulja Bhavani, Chintpurni etc.) belong
  // to the 18 Maha Shakti Peetham / regional traditions and stay untagged here.
  for(String n:new String[]{"Hinglaj Mata Temple","Naina Devi Temple","Sugandha Shakti Peeth Temple",
      "Amarnath Cave Temple","Jwalamukhi Temple","Devi Talab Temple","Ambaji Temple",
      "Guhyeshwari Temple","Manasarovar Shakti Peeth","Biraja Temple","Thirusalagramam Temple",
      "Bahula Temple","Mangal Chandika Temple","Tripura Sundari Temple","Chandranath Temple",
      "Bhramari Devi Temple","Kamakhya Temple","Yugadya Temple","Kalighat Kali Temple",
      "Alopi Devi Temple","Nartiang Durga Temple","Kiriteshwari Temple","Vishalakshi Temple",
      "Kanyakumari Bhagavathy Amman Temple","Kurukshetra Bhadrakali Temple","Gayatri Temple",
      "Shri Shail Shakti Peeth","Kankalitala Temple","Amarkantak Kali Temple","Narmada Udgam Temple",
      "Ramgiri Shakti Peeth","Katyayani Temple","Suchindram Thanumalayan Temple","Varahi Temple",
      "Bhabanipur Shakti Peeth","Mallikarjuna Temple","Bargabhima Temple","Somnath Temple",
      "Harsiddhi Temple","Panchavati Bhadrakali Temple","Vishweshwari Temple","Ambika Temple",
      "Ratnavali Temple","Janaki Temple","Nalateshwari Temple","Brajeshwari Temple",
      "Bakreshwar Temple","Jessoreshwari Temple","Phullara Temple","Nandini Temple",
      "Nagapooshani Amman Temple"})
      tag(l,n,"Shakti Peetham");
  // Pancharama Kshetras (5)
  for(String n:new String[]{"Amaravati Amareswara","Draksharamam Bhimeswara","Palakollu Ksheera",
      "Bhimavaram Somarama","Samalkot Kumararama"}) tag(l,n,"Pancharama Kshetra");
  // Ashta Vinayak, Maharashtra (8)
  tag(l,"Morgaon Mayureshwar","Ashta Vinayak - Morgaon");
  tag(l,"Siddhatek Siddhivinayak","Ashta Vinayak - Siddhatek");
  tag(l,"Pali Ballaleshwar","Ashta Vinayak - Pali");
  tag(l,"Mahad Varadvinayak","Ashta Vinayak - Mahad");
  tag(l,"Theur Chintamani","Ashta Vinayak - Theur");
  tag(l,"Lenyadri Girijatmaj","Ashta Vinayak - Lenyadri");
  tag(l,"Ozar Vighnahar","Ashta Vinayak - Ozar");
  tag(l,"Ranjangaon Mahaganapati","Ashta Vinayak - Ranjangaon");
  // Sapta Vidanga Thyagaraja temples (7)
  tag(l,"Thyagaraja Temple","Sapta Vidanga - Thiruvarur");
  tag(l,"Thirukkuvalai Brahmapureeswarar","Sapta Vidanga - Thirukkuvalai");
  tag(l,"Nagapattinam Kayarohanaswamy","Sapta Vidanga - Nagapattinam");
  tag(l,"Thirukarayil Kannayiranathar","Sapta Vidanga - Thirukarayil");
  tag(l,"Thiruvaimur Vaimurnathar","Sapta Vidanga - Thiruvaimur");
  tag(l,"Vedaranyam Vedaranyeswarar","Sapta Vidanga - Thirumaraikadu (Vedaranyam)");
  tag(l,"Thirunallar Saneeswarar","Sapta Vidanga - Thirunallar");
  return l; }
 static void tag(List<Temple> l,String namePart,String tag){
  for(Temple t:l) if(t.name.contains(namePart)){ t.addTag(tag); return; }
  throw new IllegalStateException("group tag target not found: "+namePart);
 }
 static void tagArupadai(List<Temple> l,String namePart,double lat,double lng){
  for(Temple t:l) if(t.name.contains(namePart)){ t.addTag("Arupadai Veedu"); t.lat=lat; t.lng=lng; return; }
 }
}

/** The 108 Divya Desams (106 earthly + 2 celestial), regional order:
 *  Chola Nadu 40, Nadu Nadu 2, Thondai Nadu 22, Vada Nadu 11,
 *  Malai Nadu 13, Pandya Nadu 18, Celestial 2. Existing temples in
 *  TempleData are tagged in place (match field) instead of duplicated. */
class DivyaDesamData {
 static class Entry { final int no; final String divya,region,city,state,deity,match;
  Entry(int n,String d,String r,String c,String s,String de,String m){no=n;divya=d;region=r;city=c;state=s;deity=de;match=m;} }
 public static List<Entry> entries(){ List<Entry> l=new ArrayList<>();
  l.add(new Entry(1,"Thiruvarangam","Chola Nadu","Srirangam, Trichy","Tamil Nadu","Lord Vishnu (Ranganatha)","Ranganathaswamy Temple"));
  l.add(new Entry(2,"Thirukkozhi","Chola Nadu","Uraiyur, Trichy","Tamil Nadu","Lord Vishnu (Azhagiya Manavala)",null));
  l.add(new Entry(3,"Thirukkarambanur","Chola Nadu","Uthamar Kovil, Trichy","Tamil Nadu","Lord Vishnu (Purushottama)",null));
  l.add(new Entry(4,"Thiruvellarai","Chola Nadu","Thiruvellarai, Trichy","Tamil Nadu","Lord Vishnu (Pundarikaksha)","Thiruvellarai Pundarikakshan"));
  l.add(new Entry(5,"Thiru Anbil","Chola Nadu","Anbil, Trichy","Tamil Nadu","Lord Vishnu (Vadivazhagiya Nambi)",null));
  l.add(new Entry(6,"Thirupper Nagar","Chola Nadu","Koviladi, Thanjavur","Tamil Nadu","Lord Vishnu (Appakkudathan)",null));
  l.add(new Entry(7,"Thirukkandiyur","Chola Nadu","Kandiyur, Thanjavur","Tamil Nadu","Lord Vishnu (Hara Shapa Vimochana)",null));
  l.add(new Entry(8,"Thirukkoodalur","Chola Nadu","Aduthurai, Thanjavur","Tamil Nadu","Lord Vishnu (Jagathrakshaka)",null));
  l.add(new Entry(9,"Thirukkavithalam","Chola Nadu","Kabisthalam, Thanjavur","Tamil Nadu","Lord Vishnu (Gajendra Varada)",null));
  l.add(new Entry(10,"Thiruppullamboothangudi","Chola Nadu","Pullamboothangudi, Thanjavur","Tamil Nadu","Lord Vishnu (Valvil Rama)",null));
  l.add(new Entry(11,"Thiruaadhanur","Chola Nadu","Adanur, Thanjavur","Tamil Nadu","Lord Vishnu (Aandalakkum Aiyan)",null));
  l.add(new Entry(12,"Thirukkudanthai","Chola Nadu","Kumbakonam","Tamil Nadu","Lord Vishnu (Sarangapani / Aravamudan)","Sarangapani Temple"));
  l.add(new Entry(13,"Thiruvinnagar","Chola Nadu","Oppiliappan Koil, Kumbakonam","Tamil Nadu","Lord Vishnu (Oppiliappan)","Oppiliappan Temple"));
  l.add(new Entry(14,"Thirunaraiyur","Chola Nadu","Nachiyar Koil, Kumbakonam","Tamil Nadu","Lord Vishnu (Thirunaraiyur Nambi)","Nachiyar Koil"));
  l.add(new Entry(15,"Thirucherai","Chola Nadu","Thirucherai, Kumbakonam","Tamil Nadu","Lord Vishnu (Saranatha)",null));
  l.add(new Entry(16,"Thirukkannamangai","Chola Nadu","Thirukkannamangai, Thiruvarur","Tamil Nadu","Lord Vishnu (Bhaktavatsala)",null));
  l.add(new Entry(17,"Thirukkannapuram","Chola Nadu","Thirukkannapuram, Nagapattinam","Tamil Nadu","Lord Vishnu (Sowriraja / Neelamegha)",null));
  l.add(new Entry(18,"Thirukkannangudi","Chola Nadu","Thirukkannangudi, Nagapattinam","Tamil Nadu","Lord Vishnu (Lokanatha)",null));
  l.add(new Entry(19,"Thirunagai","Chola Nadu","Nagapattinam","Tamil Nadu","Lord Vishnu (Soundararaja)",null));
  l.add(new Entry(20,"Thiruthanjai Mamani Koil","Chola Nadu","Thanjavur","Tamil Nadu","Lord Vishnu (Neelamegha, Manikundra, Veera Narasimha)",null));
  l.add(new Entry(21,"Thirunandhipura Vinnagaram","Chola Nadu","Nathan Kovil, Kumbakonam","Tamil Nadu","Lord Vishnu (Jagannatha)",null));
  l.add(new Entry(22,"Thiruvelliyangudi","Chola Nadu","Thiruvelliyangudi, Kumbakonam","Tamil Nadu","Lord Vishnu (Kola Valvil Rama)",null));
  l.add(new Entry(23,"Thiruvazhundur","Chola Nadu","Therazhundur, Mayiladuthurai","Tamil Nadu","Lord Vishnu (Devadhiraja)",null));
  l.add(new Entry(24,"Thiruchirupuliyur","Chola Nadu","Thiruchirupuliyur, Mayiladuthurai","Tamil Nadu","Lord Vishnu (Arulmaakadal)",null));
  l.add(new Entry(25,"Thiruthalaichanga Nanmadiyam","Chola Nadu","Thalaichangadu, Mayiladuthurai","Tamil Nadu","Lord Vishnu (Nanmadhiya Perumal)",null));
  l.add(new Entry(26,"Thiru Indalur","Chola Nadu","Indalur, Mayiladuthurai","Tamil Nadu","Lord Vishnu (Parimala Ranganatha)",null));
  l.add(new Entry(27,"Thirukkavalampadi","Chola Nadu","Thirunangur, Sirkazhi","Tamil Nadu","Lord Krishna (Gopalakrishna)",null));
  l.add(new Entry(28,"Thirukkazhi Seerama Vinnagaram","Chola Nadu","Sirkazhi","Tamil Nadu","Lord Vishnu (Trivikrama)",null));
  l.add(new Entry(29,"Thiru Arimeya Vinnagaram","Chola Nadu","Thirunangur, Sirkazhi","Tamil Nadu","Lord Vishnu (Kudamadu Koothan)",null));
  l.add(new Entry(30,"Thiruvan Purushothamam","Chola Nadu","Thirunangur, Sirkazhi","Tamil Nadu","Lord Vishnu (Purushottama)",null));
  l.add(new Entry(31,"Thirusemponsei Koil","Chola Nadu","Thirunangur, Sirkazhi","Tamil Nadu","Lord Vishnu (Perarulalan)",null));
  l.add(new Entry(32,"Thirumanimada Koil","Chola Nadu","Thirunangur, Sirkazhi","Tamil Nadu","Lord Vishnu (Narayana)",null));
  l.add(new Entry(33,"Thiru Vaikunta Vinnagaram","Chola Nadu","Thirunangur, Sirkazhi","Tamil Nadu","Lord Vishnu (Vaikunthanatha)",null));
  l.add(new Entry(34,"Thiruvali-Thirunagari","Chola Nadu","Thiruvali / Thirunagari, Sirkazhi","Tamil Nadu","Lord Vishnu (Lakshmi Narasimha & Vayalali Manavalan)",null));
  l.add(new Entry(35,"Thirudevanar Thogai","Chola Nadu","Thirunangur, Sirkazhi","Tamil Nadu","Lord Vishnu (Deivanayaka)",null));
  l.add(new Entry(36,"Thiruthetriyambalam","Chola Nadu","Thirunangur, Sirkazhi","Tamil Nadu","Lord Vishnu (Lakshmiranga)",null));
  l.add(new Entry(37,"Thirumanikoodam","Chola Nadu","Thirunangur, Sirkazhi","Tamil Nadu","Lord Vishnu (Varadaraja)",null));
  l.add(new Entry(38,"Thiruvellakulam","Chola Nadu","Annan Koil, Thirunangur","Tamil Nadu","Lord Vishnu (Srinivasa)",null));
  l.add(new Entry(39,"Thiruparthanpalli","Chola Nadu","Parthanpalli, Sirkazhi","Tamil Nadu","Lord Vishnu (Thamaraiyal Kelvan)",null));
  l.add(new Entry(40,"Thiruchitrakootam","Chola Nadu","Chidambaram","Tamil Nadu","Lord Vishnu (Govindaraja)",null));
  l.add(new Entry(41,"Thiruvahindrapuram","Nadu Nadu","Thiruvanthipuram, Cuddalore","Tamil Nadu","Lord Vishnu (Devanatha)",null));
  l.add(new Entry(42,"Thirukkovalur","Nadu Nadu","Thirukkoyilur","Tamil Nadu","Lord Vishnu (Trivikrama)",null));
  l.add(new Entry(43,"Thirukkachi Athigiri","Thondai Nadu","Kanchipuram","Tamil Nadu","Lord Vishnu (Varadaraja)","Varadaraja Perumal Temple"));
  l.add(new Entry(44,"Thiru Ashtabhuyakaram","Thondai Nadu","Kanchipuram","Tamil Nadu","Lord Vishnu (Adi Kesava)",null));
  l.add(new Entry(45,"Thiruthanka","Thondai Nadu","Thoopul, Kanchipuram","Tamil Nadu","Lord Vishnu (Deepa Prakasa)",null));
  l.add(new Entry(46,"Thiruvelukkai","Thondai Nadu","Kanchipuram","Tamil Nadu","Lord Narasimha (Azhagiya Singar)",null));
  l.add(new Entry(47,"Thiruneeragam","Thondai Nadu","Kanchipuram","Tamil Nadu","Lord Vishnu (Jagadeeshwara)",null));
  l.add(new Entry(48,"Thiruppadagam","Thondai Nadu","Kanchipuram","Tamil Nadu","Lord Vishnu (Pandava Thoothar)",null));
  l.add(new Entry(49,"Thirunilathingal Thundam","Thondai Nadu","Kanchipuram","Tamil Nadu","Lord Vishnu (Chandrasooda)",null));
  l.add(new Entry(50,"Thiru Ooragam","Thondai Nadu","Kanchipuram","Tamil Nadu","Lord Vishnu (Ulagalanda / Trivikrama)",null));
  l.add(new Entry(51,"Thiruvehka","Thondai Nadu","Kanchipuram","Tamil Nadu","Lord Vishnu (Yathoktakari)",null));
  l.add(new Entry(52,"Thirukkaragam","Thondai Nadu","Kanchipuram","Tamil Nadu","Lord Vishnu (Karunakara)",null));
  l.add(new Entry(53,"Thirukkarvanam","Thondai Nadu","Kanchipuram","Tamil Nadu","Lord Vishnu (Kalvan)",null));
  l.add(new Entry(54,"Thirukalvanur","Thondai Nadu","Kanchipuram","Tamil Nadu","Lord Vishnu (Adi Varaha)",null));
  l.add(new Entry(55,"Thiruppavalavannam","Thondai Nadu","Kanchipuram","Tamil Nadu","Lord Vishnu (Pavalavanna)",null));
  l.add(new Entry(56,"Thiru Parameshwara Vinnagaram","Thondai Nadu","Kanchipuram","Tamil Nadu","Lord Vishnu (Vaikunthanatha)",null));
  l.add(new Entry(57,"Thiruputkuzhi","Thondai Nadu","Thiruputkuzhi, Kanchipuram","Tamil Nadu","Lord Vishnu (Vijayaraghava)",null));
  l.add(new Entry(58,"Thiruninravur","Thondai Nadu","Thiruninravur, Tiruvallur","Tamil Nadu","Lord Vishnu (Bhaktavatsala)",null));
  l.add(new Entry(59,"Thiru Evvul","Thondai Nadu","Thiruvallur","Tamil Nadu","Lord Vishnu (Veeraraghava)",null));
  l.add(new Entry(60,"Thiruvallikeni","Thondai Nadu","Triplicane, Chennai","Tamil Nadu","Lord Krishna (Parthasarathy)","Parthasarathy Temple"));
  l.add(new Entry(61,"Thiruneermalai","Thondai Nadu","Thiruneermalai, Chennai","Tamil Nadu","Lord Vishnu (Neervanna)",null));
  l.add(new Entry(62,"Thiru Idaventhai","Thondai Nadu","Thiruvidanthai, Chengalpattu","Tamil Nadu","Lord Vishnu (Lakshmi Adi Varaha)",null));
  l.add(new Entry(63,"Thirukadalmallai","Thondai Nadu","Mahabalipuram","Tamil Nadu","Lord Vishnu (Sthalasayana)",null));
  l.add(new Entry(64,"Thirukadigai","Thondai Nadu","Sholinghur","Tamil Nadu","Lord Narasimha (Yoga Narasimha)",null));
  l.add(new Entry(65,"Thiru Ayodhi","Vada Nadu","Ayodhya","Uttar Pradesh","Lord Rama","Ram Mandir"));
  l.add(new Entry(66,"Thiru Naimisaranyam","Vada Nadu","Naimisharanya","Uttar Pradesh","Lord Vishnu (Devaraja)",null));
  l.add(new Entry(67,"Thiruppirudhi","Vada Nadu","Joshimath","Uttarakhand","Lord Vishnu (Paramapurusha)",null));
  l.add(new Entry(68,"Thirukandamennum Kadinagar","Vada Nadu","Devprayag","Uttarakhand","Lord Vishnu (Neelamegha)",null));
  l.add(new Entry(69,"Thiruvadariyasramam","Vada Nadu","Badrinath","Uttarakhand","Lord Vishnu (Badri Narayana)","Badrinath Temple"));
  l.add(new Entry(70,"Thirusalagramam","Vada Nadu","Muktinath","Nepal","Lord Vishnu (Sri Murthy)",null));
  l.add(new Entry(71,"Thiruvadamathurai","Vada Nadu","Mathura","Uttar Pradesh","Lord Krishna (Govardhanesan)",null));
  l.add(new Entry(72,"Thiruvaayppadi","Vada Nadu","Gokul","Uttar Pradesh","Lord Krishna (Navamohana)",null));
  l.add(new Entry(73,"Thiru Dwarakai","Vada Nadu","Dwarka","Gujarat","Lord Krishna (Dwarkadhish)","Dwarkadhish Temple"));
  l.add(new Entry(74,"Thiru Singavelkundram","Vada Nadu","Ahobilam","Andhra Pradesh","Lord Narasimha (Prahlada Varada)","Ahobilam Narasimha Temple"));
  l.add(new Entry(75,"Thiruvenkatam","Vada Nadu","Tirumala / Tirupati","Andhra Pradesh","Lord Venkateswara (Srinivasa)","Venkateswara Temple"));
  l.add(new Entry(76,"Thirunavay","Malai Nadu","Tirunavaya, Malappuram","Kerala","Lord Vishnu (Navamukunda)",null));
  l.add(new Entry(77,"Thiruvithuvakodu","Malai Nadu","Thiruvithuvakodu, Palakkad","Kerala","Lord Vishnu (Uyya Vandha)",null));
  l.add(new Entry(78,"Thirukatkarai","Malai Nadu","Thrikkakara, Ernakulam","Kerala","Lord Vishnu (Vamana / Katkaraiappan)",null));
  l.add(new Entry(79,"Thirumoozhikalam","Malai Nadu","Thirumoozhikkulam, Ernakulam","Kerala","Lord Vishnu (Sookthinatha)",null));
  l.add(new Entry(80,"Thiruvallavazh","Malai Nadu","Thiruvalla","Kerala","Lord Vishnu (Srivallabha)",null));
  l.add(new Entry(81,"Thirukadithanam","Malai Nadu","Thrikkodithanam, Kottayam","Kerala","Lord Vishnu (Amrutha Narayana)",null));
  l.add(new Entry(82,"Thiruchengunrur","Malai Nadu","Chengannur","Kerala","Lord Vishnu (Imayavarappan)",null));
  l.add(new Entry(83,"Thirupuliyur","Malai Nadu","Thrippuliyur, Alappuzha","Kerala","Lord Vishnu (Mayapiran)",null));
  l.add(new Entry(84,"Thiruvaranvilai","Malai Nadu","Aranmula","Kerala","Lord Krishna (Parthasarathy)","Aranmula Parthasarathy Temple"));
  l.add(new Entry(85,"Thiruvanvandoor","Malai Nadu","Thiruvanvandoor, Alappuzha","Kerala","Lord Vishnu (Pambanaiappan)",null));
  l.add(new Entry(86,"Thiruvananthapuram","Malai Nadu","Thiruvananthapuram","Kerala","Lord Vishnu (Anantha Padmanabha)","Padmanabhaswamy Temple"));
  l.add(new Entry(87,"Thiruvattaru","Malai Nadu","Thiruvattar, Kanyakumari","Tamil Nadu","Lord Vishnu (Adikesava)",null));
  l.add(new Entry(88,"Thiruvanparisaram","Malai Nadu","Thiruppathisaram, Kanyakumari","Tamil Nadu","Lord Vishnu (Thiruvazhmarban)",null));
  l.add(new Entry(89,"Thirukurungudi","Pandya Nadu","Thirukkurungudi, Tirunelveli","Tamil Nadu","Lord Vishnu (Nindra Nambi)",null));
  l.add(new Entry(90,"Thiru Srivaramangai","Pandya Nadu","Nanguneri, Tirunelveli","Tamil Nadu","Lord Vishnu (Thothadrinatha)",null));
  l.add(new Entry(91,"Thiruvaikuntham","Pandya Nadu","Srivaikuntam, Thoothukudi","Tamil Nadu","Lord Vishnu (Vaikunthanatha)",null));
  l.add(new Entry(92,"Thiruvaragunamangai","Pandya Nadu","Natham, Thoothukudi","Tamil Nadu","Lord Vishnu (Vijayasana)",null));
  l.add(new Entry(93,"Thirupuliankudi","Pandya Nadu","Thiruppulingudi, Thoothukudi","Tamil Nadu","Lord Vishnu (Kaisinavendan)",null));
  l.add(new Entry(94,"Thirutholaivillimangalam","Pandya Nadu","Tholaivillimangalam, Thoothukudi","Tamil Nadu","Lord Vishnu (Devapiran & Aravindalochana)",null));
  l.add(new Entry(95,"Thirukulandai","Pandya Nadu","Perungulam, Thoothukudi","Tamil Nadu","Lord Vishnu (Srinivasa)",null));
  l.add(new Entry(96,"Thirukolur","Pandya Nadu","Thirukkolur, Thoothukudi","Tamil Nadu","Lord Vishnu (Vaithamanidhi)",null));
  l.add(new Entry(97,"Thiruperai","Pandya Nadu","Thenthiruperai, Thoothukudi","Tamil Nadu","Lord Vishnu (Makara Nedunkuzhaikkadhan)",null));
  l.add(new Entry(98,"Thirukurugur","Pandya Nadu","Alwarthirunagari, Thoothukudi","Tamil Nadu","Lord Vishnu (Adinatha)",null));
  l.add(new Entry(99,"Thiruvilliputhur","Pandya Nadu","Srivilliputhur","Tamil Nadu","Lord Vishnu (Vadapatrasayi) & Goddess Andal","Srivilliputhur Andal Temple"));
  l.add(new Entry(100,"Thiruthangal","Pandya Nadu","Thiruthangal, Virudhunagar","Tamil Nadu","Lord Vishnu (Nindra Narayana)",null));
  l.add(new Entry(101,"Thirukoodal","Pandya Nadu","Madurai","Tamil Nadu","Lord Vishnu (Koodal Azhagar)","Koodal Azhagar Temple"));
  l.add(new Entry(102,"Thirumaliruncholai","Pandya Nadu","Alagar Kovil, Madurai","Tamil Nadu","Lord Vishnu (Kallazhagar)","Alagar Kovil"));
  l.add(new Entry(103,"Thirumogur","Pandya Nadu","Thirumogur, Madurai","Tamil Nadu","Lord Vishnu (Kalamegha)",null));
  l.add(new Entry(104,"Thirukottiyur","Pandya Nadu","Thirukoshtiyur","Tamil Nadu","Lord Vishnu (Sowmya Narayana)","Thirukoshtiyur Sowmya Narayana Temple"));
  l.add(new Entry(105,"Thirupullani","Pandya Nadu","Thiruppullani, Ramanathapuram","Tamil Nadu","Lord Vishnu (Kalyana Jagannatha)",null));
  l.add(new Entry(106,"Thirumeyyam","Pandya Nadu","Thirumeyyam, Pudukkottai","Tamil Nadu","Lord Vishnu (Sathyagirinatha)",null));
  l.add(new Entry(107,"Thirupparkadal","Celestial","Ocean of Milk (Ksheerabdhi)","Celestial","Lord Vishnu (Ksheerabdhinaatha)",null));
  l.add(new Entry(108,"Thiruparamapadam","Celestial","Sri Vaikuntham","Celestial","Lord Vishnu (Paramapadanatha)",null));
  return l; }
 /** Tag existing temples / append missing Divya Desams. Returns count tagged+added. */
 public static int mergeInto(List<Temple> all){ int count=0;
  for(Entry e: entries()){ Temple found=null;
   if(e.match!=null) for(Temple t: all) if(t.name.contains(e.match)){ found=t; break; }
   String tag="Divya Desam #"+e.no+" - "+e.region+" - "+e.divya;
   if(found!=null){ found.addTag(tag); }
   else if(e.state.equals("Celestial")){ Temple t=new Temple(e.divya+" (Divya Desam)",e.city,e.state,e.deity,
     "Celestial abode - no earthly darshan hours","-",
     "One of the 2 celestial Divya Desams, beyond the earthly 106. No map location."); t.addTag(tag); all.add(t); }
   else { Temple t=new Temple(e.divya+" Temple",e.city,e.state,e.deity,
     "Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM (approx; varies)",
     "Morning and evening poojas / aarti (approx)",
     "108 Divya Desam ("+e.region+") sung by the Alvars. Timings approximate - verify before visiting."); t.addTag(tag); all.add(t); }
   count++; }
  return count; }
}
