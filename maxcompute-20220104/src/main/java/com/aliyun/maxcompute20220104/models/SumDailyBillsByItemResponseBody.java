// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class SumDailyBillsByItemResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     */
    @NameInMap("data")
    public SumDailyBillsByItemResponseBodyData data;

    /**
     * <p>The HTTP status code. Valid values:</p>
     * <ul>
     * <li>1xx: informational response. The request was received and is being processed.</li>
     * <li>2xx: success. The request was successfully received, understood, and accepted by the server.</li>
     * <li>3xx: redirection. The request was redirected and further action is required to complete it.</li>
     * <li>4xx: client error. The request contains bad syntax, invalid parameters, or cannot be fulfilled.</li>
     * <li>5xx: server error. The server failed to fulfill the request due to other reasons.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0bc3b4ab17217876841756121e1349</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static SumDailyBillsByItemResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SumDailyBillsByItemResponseBody self = new SumDailyBillsByItemResponseBody();
        return TeaModel.build(map, self);
    }

    public SumDailyBillsByItemResponseBody setData(SumDailyBillsByItemResponseBodyData data) {
        this.data = data;
        return this;
    }
    public SumDailyBillsByItemResponseBodyData getData() {
        return this.data;
    }

    public SumDailyBillsByItemResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public SumDailyBillsByItemResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBillsItemBills extends TeaModel {
        /**
         * <p>The cost.</p>
         * 
         * <strong>example:</strong>
         * <p>433</p>
         */
        @NameInMap("cost")
        public String cost;

        /**
         * <p>The currency.</p>
         * 
         * <strong>example:</strong>
         * <p>RMB</p>
         */
        @NameInMap("currency")
        public String currency;

        /**
         * <p>The value is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>empty</p>
         */
        @NameInMap("itemName")
        public String itemName;

        /**
         * <p>The percentage of the cost in the current total cost. The value does not include the percent sign.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("percentage")
        public Double percentage;

        public static SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBillsItemBills build(java.util.Map<String, ?> map) throws Exception {
            SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBillsItemBills self = new SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBillsItemBills();
            return TeaModel.build(map, self);
        }

        public SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBillsItemBills setCost(String cost) {
            this.cost = cost;
            return this;
        }
        public String getCost() {
            return this.cost;
        }

        public SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBillsItemBills setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBillsItemBills setItemName(String itemName) {
            this.itemName = itemName;
            return this;
        }
        public String getItemName() {
            return this.itemName;
        }

        public SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBillsItemBills setPercentage(Double percentage) {
            this.percentage = percentage;
            return this;
        }
        public Double getPercentage() {
            return this.percentage;
        }

    }

    public static class SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBills extends TeaModel {
        /**
         * <p>The cost information.</p>
         * 
         * <strong>example:</strong>
         * <p>31</p>
         */
        @NameInMap("cost")
        public String cost;

        /**
         * <p>The currency.</p>
         * 
         * <strong>example:</strong>
         * <p>RMB</p>
         */
        @NameInMap("currency")
        public String currency;

        /**
         * <p>The statistics date. The format is yyyyMMdd.</p>
         * 
         * <strong>example:</strong>
         * <p>20260409</p>
         */
        @NameInMap("dateTime")
        public String dateTime;

        /**
         * <p>The list of billable items.</p>
         */
        @NameInMap("itemBills")
        public java.util.List<SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBillsItemBills> itemBills;

        public static SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBills build(java.util.Map<String, ?> map) throws Exception {
            SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBills self = new SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBills();
            return TeaModel.build(map, self);
        }

        public SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBills setCost(String cost) {
            this.cost = cost;
            return this;
        }
        public String getCost() {
            return this.cost;
        }

        public SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBills setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBills setDateTime(String dateTime) {
            this.dateTime = dateTime;
            return this;
        }
        public String getDateTime() {
            return this.dateTime;
        }

        public SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBills setItemBills(java.util.List<SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBillsItemBills> itemBills) {
            this.itemBills = itemBills;
            return this;
        }
        public java.util.List<SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBillsItemBills> getItemBills() {
            return this.itemBills;
        }

    }

    public static class SumDailyBillsByItemResponseBodyDataItemSummaryBills extends TeaModel {
        /**
         * <p>The currency.</p>
         * 
         * <strong>example:</strong>
         * <p>RMB</p>
         */
        @NameInMap("currency")
        public String currency;

        /**
         * <p>The summary information of daily bills.</p>
         */
        @NameInMap("dailySumBills")
        public java.util.List<SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBills> dailySumBills;

        /**
         * <p>The item name. If the billable item type is PROJECT, this parameter indicates the instance name. If the billable item type is FEE_ITEM, the value may be DRStorage, ComputationSql, Storage, or others. If the value represents the total sum, the default value $sum is used.</p>
         * 
         * <strong>example:</strong>
         * <p>DRStorage</p>
         */
        @NameInMap("itemName")
        public String itemName;

        /**
         * <p>The percentage of the cost in the current total cost. The value does not include the percent sign.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("percentage")
        public Double percentage;

        /**
         * <p>The specification type. Valid values:</p>
         * <ul>
         * <li>OdpsStandard: pay-as-you-go Standard Edition</li>
         * <li>OdpsPlusStandard: subscription</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OdpsStandard</p>
         */
        @NameInMap("specCode")
        public String specCode;

        /**
         * <p>The total cost of the following billable items.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        @NameInMap("totalCost")
        public String totalCost;

        public static SumDailyBillsByItemResponseBodyDataItemSummaryBills build(java.util.Map<String, ?> map) throws Exception {
            SumDailyBillsByItemResponseBodyDataItemSummaryBills self = new SumDailyBillsByItemResponseBodyDataItemSummaryBills();
            return TeaModel.build(map, self);
        }

        public SumDailyBillsByItemResponseBodyDataItemSummaryBills setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public SumDailyBillsByItemResponseBodyDataItemSummaryBills setDailySumBills(java.util.List<SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBills> dailySumBills) {
            this.dailySumBills = dailySumBills;
            return this;
        }
        public java.util.List<SumDailyBillsByItemResponseBodyDataItemSummaryBillsDailySumBills> getDailySumBills() {
            return this.dailySumBills;
        }

        public SumDailyBillsByItemResponseBodyDataItemSummaryBills setItemName(String itemName) {
            this.itemName = itemName;
            return this;
        }
        public String getItemName() {
            return this.itemName;
        }

        public SumDailyBillsByItemResponseBodyDataItemSummaryBills setPercentage(Double percentage) {
            this.percentage = percentage;
            return this;
        }
        public Double getPercentage() {
            return this.percentage;
        }

        public SumDailyBillsByItemResponseBodyDataItemSummaryBills setSpecCode(String specCode) {
            this.specCode = specCode;
            return this;
        }
        public String getSpecCode() {
            return this.specCode;
        }

        public SumDailyBillsByItemResponseBodyDataItemSummaryBills setTotalCost(String totalCost) {
            this.totalCost = totalCost;
            return this;
        }
        public String getTotalCost() {
            return this.totalCost;
        }

    }

    public static class SumDailyBillsByItemResponseBodyData extends TeaModel {
        /**
         * <p>The summary information of billable items.</p>
         */
        @NameInMap("itemSummaryBills")
        public java.util.List<SumDailyBillsByItemResponseBodyDataItemSummaryBills> itemSummaryBills;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("pageNumber")
        public Long pageNumber;

        /**
         * <p>The number of records per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The total number of records.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static SumDailyBillsByItemResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SumDailyBillsByItemResponseBodyData self = new SumDailyBillsByItemResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SumDailyBillsByItemResponseBodyData setItemSummaryBills(java.util.List<SumDailyBillsByItemResponseBodyDataItemSummaryBills> itemSummaryBills) {
            this.itemSummaryBills = itemSummaryBills;
            return this;
        }
        public java.util.List<SumDailyBillsByItemResponseBodyDataItemSummaryBills> getItemSummaryBills() {
            return this.itemSummaryBills;
        }

        public SumDailyBillsByItemResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public SumDailyBillsByItemResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public SumDailyBillsByItemResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
