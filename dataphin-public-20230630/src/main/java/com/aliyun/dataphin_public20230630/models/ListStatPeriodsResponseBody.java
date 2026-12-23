// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListStatPeriodsResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check Message together with this code to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The paginated results returned based on the filtering conditions, including TotalCount and Items on the current page.</p>
     */
    @NameInMap("Data")
    public ListStatPeriodsResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The business success depends on Success and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message of the request. If the request fails, check Code and RequestId together with this message to locate the issue.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The tracking ID of the request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. If the value is false, check Code and Message. If the value is true, read Data.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListStatPeriodsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListStatPeriodsResponseBody self = new ListStatPeriodsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListStatPeriodsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListStatPeriodsResponseBody setData(ListStatPeriodsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListStatPeriodsResponseBodyData getData() {
        return this.data;
    }

    public ListStatPeriodsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListStatPeriodsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListStatPeriodsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListStatPeriodsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListStatPeriodsResponseBodyDataItems extends TeaModel {
        /**
         * <p>The code of the associated calendar. This can be empty if no calendar is associated. You only need to pass StatPeriodId when creating a derived metric.</p>
         * 
         * <strong>example:</strong>
         * <p>trade_calendar</p>
         */
        @NameInMap("CalendarCode")
        public String calendarCode;

        /**
         * <p>The name of the associated calendar. This can be empty if no calendar is associated.</p>
         * 
         * <strong>example:</strong>
         * <p>Trading calendar</p>
         */
        @NameInMap("CalendarName")
        public String calendarName;

        /**
         * <p>The business description of the statistical period.</p>
         * 
         * <strong>example:</strong>
         * <p>Last 1 day</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The Chinese name of the statistical period.</p>
         * 
         * <strong>example:</strong>
         * <p>最近1天</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The English name of the statistical period.</p>
         * 
         * <strong>example:</strong>
         * <p>1d</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The end boundary defined for the statistical period. Read this together with PeriodStart and PeriodType.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;${bizdate}&quot;</p>
         */
        @NameInMap("PeriodEnd")
        public String periodEnd;

        /**
         * <p>The start boundary defined for the statistical period. Read this together with PeriodEnd and PeriodType.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;${bizdate}&quot;</p>
         */
        @NameInMap("PeriodStart")
        public String periodStart;

        /**
         * <p>The time granularity of the statistical period. Valid values: DAY (day), HOUR (hour), and MINUTE (minute).</p>
         * 
         * <strong>example:</strong>
         * <p>DAY</p>
         */
        @NameInMap("PeriodType")
        public String periodType;

        /**
         * <p>The statistical period ID. Use the same StatPeriodId in GetDerivedIndexOptions and BatchCreateDerivedIndexes.</p>
         * 
         * <strong>example:</strong>
         * <p>120024</p>
         */
        @NameInMap("StatPeriodId")
        public Long statPeriodId;

        public static ListStatPeriodsResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListStatPeriodsResponseBodyDataItems self = new ListStatPeriodsResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListStatPeriodsResponseBodyDataItems setCalendarCode(String calendarCode) {
            this.calendarCode = calendarCode;
            return this;
        }
        public String getCalendarCode() {
            return this.calendarCode;
        }

        public ListStatPeriodsResponseBodyDataItems setCalendarName(String calendarName) {
            this.calendarName = calendarName;
            return this;
        }
        public String getCalendarName() {
            return this.calendarName;
        }

        public ListStatPeriodsResponseBodyDataItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListStatPeriodsResponseBodyDataItems setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListStatPeriodsResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListStatPeriodsResponseBodyDataItems setPeriodEnd(String periodEnd) {
            this.periodEnd = periodEnd;
            return this;
        }
        public String getPeriodEnd() {
            return this.periodEnd;
        }

        public ListStatPeriodsResponseBodyDataItems setPeriodStart(String periodStart) {
            this.periodStart = periodStart;
            return this;
        }
        public String getPeriodStart() {
            return this.periodStart;
        }

        public ListStatPeriodsResponseBodyDataItems setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

        public ListStatPeriodsResponseBodyDataItems setStatPeriodId(Long statPeriodId) {
            this.statPeriodId = statPeriodId;
            return this;
        }
        public Long getStatPeriodId() {
            return this.statPeriodId;
        }

    }

    public static class ListStatPeriodsResponseBodyData extends TeaModel {
        /**
         * <p>The list of statistical periods on the current page. An empty array is returned if no matching records are found or the last page is exceeded.</p>
         */
        @NameInMap("Items")
        public java.util.List<ListStatPeriodsResponseBodyDataItems> items;

        /**
         * <p>The total number of entries that meet the filtering conditions. You can stop pagination when the number of retrieved entries reaches this value.</p>
         * 
         * <strong>example:</strong>
         * <p>13</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListStatPeriodsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListStatPeriodsResponseBodyData self = new ListStatPeriodsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListStatPeriodsResponseBodyData setItems(java.util.List<ListStatPeriodsResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListStatPeriodsResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListStatPeriodsResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
