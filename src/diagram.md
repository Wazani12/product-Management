                      ┌────────────────┐
                      │   Product      │
                      │────────────────│
                      │ - id           │
                      │ - name         │
                      │ - price        │
                      │ - quantity     │
                      │────────────────│
                      │ + display()    │
                      │ + totalValue() │
                      └─────▲──────────┘
                            │
      ┌─────────────────────│
      │                                                                   
┌──────────────────┐           
│  FoodProduct     │        
│──────────────────│                                                    
│ - expirationDate │        
│──────────────────│            
│ + display()      │            
│ + totalValue()   │        
└──────────────────┘            

                                ┌─────────────────────────┐
                                │   StockManager          │
                                │─────────────────────────│
                                │ - product: Product      │
                                │─────────────────────────│
                                │ + addProduct()          │
                                │ + editProduct()         │
                                │ + deleteProduct()       │
                                │ + displayProduct()      │
                                │ + calculateTotalValue() │
                                └─────────────────────────┘

                                                            
