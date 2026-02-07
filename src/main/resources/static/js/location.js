const data = {
	India: {
		Karnataka: ["Bangalore", "Mysore", "Mangalore", "Hubli", "Belgaum"],
		Maharashtra: ["Mumbai", "Pune", "Nagpur", "Nashik", "Aurangabad"],
		TamilNadu: ["Chennai", "Coimbatore", "Madurai", "Trichy", "Salem"],
		Telangana: ["Hyderabad", "Warangal", "Karimnagar", "Nizamabad"],
		AndhraPradesh: ["Visakhapatnam", "Vijayawada", "Guntur", "Tirupati"],
		Kerala: ["Kochi", "Trivandrum", "Kozhikode", "Thrissur"],
		Delhi: ["New Delhi", "Dwarka", "Rohini", "Saket"],
		Gujarat: ["Ahmedabad", "Surat", "Vadodara", "Rajkot"],
		Rajasthan: ["Jaipur", "Udaipur", "Jodhpur", "Kota"],
		WestBengal: ["Kolkata", "Howrah", "Durgapur", "Siliguri"],
		UttarPradesh: ["Lucknow", "Noida", "Ghaziabad", "Kanpur", "Agra"],
		MadhyaPradesh: ["Bhopal", "Indore", "Jabalpur", "Gwalior"],
		Punjab: ["Chandigarh", "Amritsar", "Ludhiana", "Jalandhar"],
		Haryana: ["Gurgaon", "Faridabad", "Panipat", "Ambala"],
		Bihar: ["Patna", "Gaya", "Bhagalpur", "Muzaffarpur"],
		Odisha: ["Bhubaneswar", "Cuttack", "Rourkela"],
		Assam: ["Guwahati", "Dibrugarh", "Silchar"],
		JammuAndKashmir: ["Srinagar", "Jammu"],
		HimachalPradesh: ["Shimla", "Manali", "Dharamshala"],
		Uttarakhand: ["Dehradun", "Haridwar", "Nainital"]
	},

	USA: {
		California: ["Los Angeles", "San Diego", "San Francisco", "San Jose"],
		Texas: ["Dallas", "Austin", "Houston", "San Antonio"],
		NewYork: ["New York City", "Buffalo", "Rochester"],
		Florida: ["Miami", "Orlando", "Tampa", "Jacksonville"],
		Illinois: ["Chicago", "Naperville", "Springfield"],
		Washington: ["Seattle", "Tacoma", "Bellevue"],
		Massachusetts: ["Boston", "Cambridge", "Worcester"],
		NewJersey: ["Newark", "Jersey City", "Edison"],
		Pennsylvania: ["Philadelphia", "Pittsburgh", "Harrisburg"],
		Ohio: ["Columbus", "Cleveland", "Cincinnati"],
		Georgia: ["Atlanta", "Savannah", "Augusta"]
	},

	Canada: {
		Ontario: ["Toronto", "Ottawa", "Mississauga", "Hamilton"],
		BritishColumbia: ["Vancouver", "Surrey", "Burnaby"],
		Alberta: ["Calgary", "Edmonton"],
		Quebec: ["Montreal", "Quebec City", "Laval"],
		Manitoba: ["Winnipeg"]
	},

	UK: {
		England: ["London", "Manchester", "Birmingham", "Leeds"],
		Scotland: ["Edinburgh", "Glasgow", "Aberdeen"],
		Wales: ["Cardiff", "Swansea"],
		NorthernIreland: ["Belfast", "Derry"]
	},

	Australia: {
		NewSouthWales: ["Sydney", "Newcastle", "Wollongong"],
		Victoria: ["Melbourne", "Geelong"],
		Queensland: ["Brisbane", "Gold Coast", "Cairns"],
		WesternAustralia: ["Perth", "Fremantle"],
		SouthAustralia: ["Adelaide"]
	},

	Germany: {
		Bavaria: ["Munich", "Nuremberg"],
		Berlin: ["Berlin"],
		NorthRhineWestphalia: ["Cologne", "Dusseldorf", "Dortmund"],
		BadenWurttemberg: ["Stuttgart", "Heidelberg"],
		Hamburg: ["Hamburg"]
	},

	France: {
		IleDeFrance: ["Paris", "Versailles"],
		Provence: ["Marseille", "Nice"],
		AuvergneRhoneAlpes: ["Lyon", "Grenoble"],
		Occitanie: ["Toulouse", "Montpellier"]
	},

	Japan: {
		Tokyo: ["Tokyo", "Shinjuku", "Shibuya"],
		Osaka: ["Osaka", "Sakai"],
		Kyoto: ["Kyoto"],
		Kanagawa: ["Yokohama", "Kawasaki"],
		Aichi: ["Nagoya"]
	},

	UAE: {
		Dubai: ["Dubai"],
		AbuDhabi: ["Abu Dhabi"],
		Sharjah: ["Sharjah"],
		Ajman: ["Ajman"]
	},

	Singapore: {
		Central: ["Orchard", "Marina Bay"],
		North: ["Woodlands", "Yishun"],
		East: ["Tampines", "Pasir Ris"],
		West: ["Jurong", "Clementi"]
	}
};


function loadCountries() {
	let c = document.getElementById("country");
	c.innerHTML = "<option value=''>Select Country</option>";
	for (let k in data) c.innerHTML += `<option>${k}</option>`;
}

function loadStates() {
	let s = document.getElementById("state");
	let c = document.getElementById("country").value;
	s.innerHTML = "<option value=''>Select State</option>";
	for (let k in data[c]) s.innerHTML += `<option>${k}</option>`;
}

function loadCities() {
	let c = document.getElementById("country").value;
	let s = document.getElementById("state").value;
	let city = document.getElementById("city");
	city.innerHTML = "<option value=''>Select City</option>";
	data[c][s].forEach(x => city.innerHTML += `<option>${x}</option>`);
}
