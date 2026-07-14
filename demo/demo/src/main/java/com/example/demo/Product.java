<!-- ==========================================
     BILLING SYSTEM FORM (HTML)
     ========================================== -->
<div class="billing-container" style="margin-top: 30px; margin-bottom: 30px; padding: 20px; border: 1px solid #333; background-color: #1a1a1a; border-radius: 8px; color: #fff;">
    <h2 style="margin-top: 0; color: #4CAF50;">Create Bill (Sell Items)</h2>
    
    <form id="mainBillingForm">
        <div style="margin-bottom: 15px;">
            <label for="billProductSelect" style="display: block; margin-bottom: 5px; font-weight: bold;">Select Product:</label>
            <select id="billProductSelect" required style="width: 100%; padding: 10px; background-color: #2a2a2a; color: #fff; border: 1px solid #444; border-radius: 4px;">
                <!-- JavaScript automatically isme products load karega -->
            </select>
        </div>

        <div style="margin-bottom: 15px;">
            <label for="billProductQty" style="display: block; margin-bottom: 5px; font-weight: bold;">Quantity:</label>
            <input type="number" id="billProductQty" value="1" min="1" required style="width: 100%; padding: 10px; background-color: #2a2a2a; color: #fff; border: 1px solid #444; border-radius: 4px;">
        </div>

        <button type="submit" style="background-color: #4CAF50; color: white; padding: 12px 20px; border: none; border-radius: 4px; cursor: pointer; font-size: 16px; font-weight: bold; width: 100%;">
            Add to Bill & Update Stock
        </button>
    </form>

    <!-- Retail Invoice Result Section -->
    <div id="invoiceResult" style="display: none; margin-top: 25px; padding: 15px; border: 2px dashed #4CAF50; background-color: #111; border-radius: 6px;">
        <h3 style="margin-top: 0; color: #4CAF50; text-align: center; border-bottom: 1px solid #333; padding-bottom: 10px;">Retail Invoice</h3>
        
        <ul id="billItemsList" style="list-style-type: none; padding-left: 0; margin-bottom: 15px;">
            <!-- Added items yahan show honge -->
        </ul>
        
        <div style="display: flex; justify-content: space-between; font-weight: bold; font-size: 18px; border-top: 1px solid #333; padding-top: 10px;">
            <span>Grand Total:</span>
            <span>₹<span id="finalTotalAmount">0</span></span>
        </div>
    </div>
</div>
