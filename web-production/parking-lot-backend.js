// Permit types enum
const PermitTypes = {
  Blue: 'Blue',
  Yellow: 'Yellow',
  Green: 'Green',
  Red: 'Red'
};

// ParkingLot class
class ParkingLot {
  constructor(name, capacity, permitType) {
    this.name = name;
    this.capacity = capacity;
    this.occupied = 0;
    this.allowedPermitTypes = [permitType];
    this.nearFullThreshold = 10;
  }

  isNearFull() {
    return (this.capacity - this.occupied) <= this.nearFullThreshold;
  }

  getOccupiedCount() {
    return this.occupied;
  }

  parkCar(permitType) {
    if (!this.allowedPermitTypes.includes(permitType)) {
      return { success: false };
    }
    if (this.occupied < this.capacity) {
      this.occupied++;
      return { success: true };
    } else {
      return { success: false };
    }
  }

  leaveLot() {
    if (this.occupied > 0) {
      this.occupied--;
      return { success: true };
    }
    return { success: false };
  }
}

// ParkingLotManager class
class ParkingLotManager {
  constructor() {
    this.lots = {};
    this.initLots();
    this.loadOccupancy();
  }

  initLots() {
    const lotData = [
      ['Blue','Concorde',195], ['Blue','Voyager Extended',23], ['Blue','Village Extended',48], ['Blue','Discovery',53],
      ['Blue','Citation',130], ['Blue','Lindbergh',126], ['Blue','Sabre',64], ['Blue','Eagle',38], ['Blue','Tomcat',64],
      ['Blue','Corsair',54], ['Blue','Dragon',20], ['Yellow','Voyager',232], ['Yellow','Cochran',140], ['Yellow','Armstrong',352],
      ['Yellow','Columbia',154], ['Yellow','Shepard',86], ['Yellow','Mercury',16], ['Yellow','Titan',34], ['Green','Yeager',85],
      ['Green','Mustang',120], ['Green','Armstrong',352], ['Green','Enterprise',274], ['Red','Village',359], ['Red','Village Extended',48]
    ];
    lotData.forEach(([permit, name, cap]) => {
      this.lots[name] = new ParkingLot(name, cap, permit);
    });
  }

  saveOccupancy() {
    const occ = {};
    Object.keys(this.lots).forEach(name => occ[name] = this.lots[name].occupied);
    localStorage.setItem('parkingLotOccupancy', JSON.stringify(occ));
  }

  loadOccupancy() {
    try {
      const occ = JSON.parse(localStorage.getItem('parkingLotOccupancy') || '{}');
      Object.keys(occ).forEach(name => {
        if (this.lots[name]) this.lots[name].occupied = occ[name];
      });
    } catch (e) {}
  }

  getLotsByPermitType(permitType) {
    return Object.values(this.lots).filter(lot => lot.allowedPermitTypes.includes(permitType));
  }

  getLotByName(name) {
    return this.lots[name] || null;
  }

  parkCar(lotName, permitType) {
    const lot = this.getLotByName(lotName);
    if (!lot) return { success: false };
    const result = lot.parkCar(permitType);
    this.saveOccupancy();
    return result;
  }

  leaveLot(lotName) {
    const lot = this.getLotByName(lotName);
    if (!lot) return { success: false };
    const result = lot.leaveLot();
    this.saveOccupancy();
    return result;
  }
}

// Expose manager globally for other scripts
window.ParkingLotManager = new ParkingLotManager();
window.PermitTypes = PermitTypes;
