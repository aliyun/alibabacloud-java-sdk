// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20220616.models;

import com.aliyun.tea.*;

public class ListImportedLogsByProdResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     */
    @NameInMap("Data")
    public java.util.List<ListImportedLogsByProdResponseBodyData> data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>6276D891-*****-55B2-87B9-74D413F7****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListImportedLogsByProdResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListImportedLogsByProdResponseBody self = new ListImportedLogsByProdResponseBody();
        return TeaModel.build(map, self);
    }

    public ListImportedLogsByProdResponseBody setData(java.util.List<ListImportedLogsByProdResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListImportedLogsByProdResponseBodyData> getData() {
        return this.data;
    }

    public ListImportedLogsByProdResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListImportedLogsByProdResponseBodyData extends TeaModel {
        /**
         * <p>Indicates whether new accounts are automatically onboarded. Valid values:</p>
         * <ul>
         * <li>1: Automatically onboarded. </li>
         * <li>0: Not automatically onboarded.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AutoImported")
        public Integer autoImported;

        /**
         * <p>The multi-cloud code. Valid values:</p>
         * <ul>
         * <li>hcloud: Huawei Cloud.</li>
         * <li>qcloud: Tencent Cloud.</li>
         * <li>aliyun: Alibaba Cloud.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>hcloud</p>
         */
        @NameInMap("CloudCode")
        public String cloudCode;

        /**
         * <p>Indicates whether the log is onboarded. Valid values:</p>
         * <ul>
         * <li>1: Onboarded. </li>
         * <li>0: Not onboarded.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Imported")
        public Integer imported;

        /**
         * <p>The number of users that have onboarded the log.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("ImportedUserCount")
        public Integer importedUserCount;

        /**
         * <p>The log code.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_siem_waf_xxxxx</p>
         */
        @NameInMap("LogCode")
        public String logCode;

        /**
         * <p>The log display code.</p>
         * 
         * <strong>example:</strong>
         * <p>${siem.prod. cloud_siem_waf_xxxxx}</p>
         */
        @NameInMap("LogMdsCode")
        public String logMdsCode;

        /**
         * <p>The log type. Valid values:</p>
         * <ul>
         * <li>1: Centralized onboarding. </li>
         * <li>2: Predefined Log Service. </li>
         * <li>3: Custom Log Service.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LogType")
        public Integer logType;

        /**
         * <p>The last onboarding time of the log. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-11-23 12:30:00</p>
         */
        @NameInMap("ModifyTime")
        public String modifyTime;

        /**
         * <p>The product code corresponding to the log.</p>
         * 
         * <strong>example:</strong>
         * <p>qcloud_waf</p>
         */
        @NameInMap("ProdCode")
        public String prodCode;

        /**
         * <p>The total number of users for the log.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("TotalUserCount")
        public Integer totalUserCount;

        /**
         * <p>The number of users that have not onboarded the log.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("UnImportedUserCount")
        public Integer unImportedUserCount;

        public static ListImportedLogsByProdResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListImportedLogsByProdResponseBodyData self = new ListImportedLogsByProdResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListImportedLogsByProdResponseBodyData setAutoImported(Integer autoImported) {
            this.autoImported = autoImported;
            return this;
        }
        public Integer getAutoImported() {
            return this.autoImported;
        }

        public ListImportedLogsByProdResponseBodyData setCloudCode(String cloudCode) {
            this.cloudCode = cloudCode;
            return this;
        }
        public String getCloudCode() {
            return this.cloudCode;
        }

        public ListImportedLogsByProdResponseBodyData setImported(Integer imported) {
            this.imported = imported;
            return this;
        }
        public Integer getImported() {
            return this.imported;
        }

        public ListImportedLogsByProdResponseBodyData setImportedUserCount(Integer importedUserCount) {
            this.importedUserCount = importedUserCount;
            return this;
        }
        public Integer getImportedUserCount() {
            return this.importedUserCount;
        }

        public ListImportedLogsByProdResponseBodyData setLogCode(String logCode) {
            this.logCode = logCode;
            return this;
        }
        public String getLogCode() {
            return this.logCode;
        }

        public ListImportedLogsByProdResponseBodyData setLogMdsCode(String logMdsCode) {
            this.logMdsCode = logMdsCode;
            return this;
        }
        public String getLogMdsCode() {
            return this.logMdsCode;
        }

        public ListImportedLogsByProdResponseBodyData setLogType(Integer logType) {
            this.logType = logType;
            return this;
        }
        public Integer getLogType() {
            return this.logType;
        }

        public ListImportedLogsByProdResponseBodyData setModifyTime(String modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public String getModifyTime() {
            return this.modifyTime;
        }

        public ListImportedLogsByProdResponseBodyData setProdCode(String prodCode) {
            this.prodCode = prodCode;
            return this;
        }
        public String getProdCode() {
            return this.prodCode;
        }

        public ListImportedLogsByProdResponseBodyData setTotalUserCount(Integer totalUserCount) {
            this.totalUserCount = totalUserCount;
            return this;
        }
        public Integer getTotalUserCount() {
            return this.totalUserCount;
        }

        public ListImportedLogsByProdResponseBodyData setUnImportedUserCount(Integer unImportedUserCount) {
            this.unImportedUserCount = unImportedUserCount;
            return this;
        }
        public Integer getUnImportedUserCount() {
            return this.unImportedUserCount;
        }

    }

}
