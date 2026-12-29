// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20220616.models;

import com.aliyun.tea.*;

public class ListDeliveryResponseBody extends TeaModel {
    /**
     * <p>The detailed response data.</p>
     */
    @NameInMap("Data")
    public ListDeliveryResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>6276D891-58D4-55B2-87B9-74D413F7****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListDeliveryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDeliveryResponseBody self = new ListDeliveryResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDeliveryResponseBody setData(ListDeliveryResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListDeliveryResponseBodyData getData() {
        return this.data;
    }

    public ListDeliveryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListDeliveryResponseBodyDataProductListLogListExtraParameters extends TeaModel {
        /**
         * <p>The identifier of the extended parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>flag</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The value of the extended parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>value</p>
         */
        @NameInMap("Value")
        public String value;

        public static ListDeliveryResponseBodyDataProductListLogListExtraParameters build(java.util.Map<String, ?> map) throws Exception {
            ListDeliveryResponseBodyDataProductListLogListExtraParameters self = new ListDeliveryResponseBodyDataProductListLogListExtraParameters();
            return TeaModel.build(map, self);
        }

        public ListDeliveryResponseBodyDataProductListLogListExtraParameters setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListDeliveryResponseBodyDataProductListLogListExtraParameters setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ListDeliveryResponseBodyDataProductListLogList extends TeaModel {
        /**
         * <p>Specifies whether the log delivery switch can be operated. Only the delegated administrator of Threat Analysis can operate the log delivery switch. Valid values:</p>
         * <ul>
         * <li>true: The switch can be operated.</li>
         * <li>false: The switch cannot be operated.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CanOperateOrNot")
        public Boolean canOperateOrNot;

        /**
         * <p>The extended parameters.</p>
         */
        @NameInMap("ExtraParameters")
        public java.util.List<ListDeliveryResponseBodyDataProductListLogListExtraParameters> extraParameters;

        /**
         * <p>The log code.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_siem_config_log</p>
         */
        @NameInMap("LogCode")
        public String logCode;

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated and can be ignored.</p>
         * 
         * <strong>example:</strong>
         * <p>audit log</p>
         */
        @NameInMap("LogName")
        public String logName;

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated and can be ignored.</p>
         * 
         * <strong>example:</strong>
         * <p>audit log</p>
         */
        @NameInMap("LogNameEn")
        public String logNameEn;

        /**
         * <p>The log language code used to display multilingual names.</p>
         * 
         * <strong>example:</strong>
         * <p>${sas.cloudsiem.prod.cloud_siem_aegis_crack_from_beaver}</p>
         */
        @NameInMap("LogNameKey")
        public String logNameKey;

        /**
         * <p>The log delivery status. Valid values:</p>
         * <ul>
         * <li>true: Delivering.  </li>
         * <li>false: Delivery disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Status")
        public Boolean status;

        /**
         * <p>The topic of the log in the Logstore. It is an index field of the Logstore and can be used to distinguish different logs.</p>
         * 
         * <strong>example:</strong>
         * <p>sas_login_event</p>
         */
        @NameInMap("Topic")
        public String topic;

        public static ListDeliveryResponseBodyDataProductListLogList build(java.util.Map<String, ?> map) throws Exception {
            ListDeliveryResponseBodyDataProductListLogList self = new ListDeliveryResponseBodyDataProductListLogList();
            return TeaModel.build(map, self);
        }

        public ListDeliveryResponseBodyDataProductListLogList setCanOperateOrNot(Boolean canOperateOrNot) {
            this.canOperateOrNot = canOperateOrNot;
            return this;
        }
        public Boolean getCanOperateOrNot() {
            return this.canOperateOrNot;
        }

        public ListDeliveryResponseBodyDataProductListLogList setExtraParameters(java.util.List<ListDeliveryResponseBodyDataProductListLogListExtraParameters> extraParameters) {
            this.extraParameters = extraParameters;
            return this;
        }
        public java.util.List<ListDeliveryResponseBodyDataProductListLogListExtraParameters> getExtraParameters() {
            return this.extraParameters;
        }

        public ListDeliveryResponseBodyDataProductListLogList setLogCode(String logCode) {
            this.logCode = logCode;
            return this;
        }
        public String getLogCode() {
            return this.logCode;
        }

        public ListDeliveryResponseBodyDataProductListLogList setLogName(String logName) {
            this.logName = logName;
            return this;
        }
        public String getLogName() {
            return this.logName;
        }

        public ListDeliveryResponseBodyDataProductListLogList setLogNameEn(String logNameEn) {
            this.logNameEn = logNameEn;
            return this;
        }
        public String getLogNameEn() {
            return this.logNameEn;
        }

        public ListDeliveryResponseBodyDataProductListLogList setLogNameKey(String logNameKey) {
            this.logNameKey = logNameKey;
            return this;
        }
        public String getLogNameKey() {
            return this.logNameKey;
        }

        public ListDeliveryResponseBodyDataProductListLogList setStatus(Boolean status) {
            this.status = status;
            return this;
        }
        public Boolean getStatus() {
            return this.status;
        }

        public ListDeliveryResponseBodyDataProductListLogList setTopic(String topic) {
            this.topic = topic;
            return this;
        }
        public String getTopic() {
            return this.topic;
        }

    }

    public static class ListDeliveryResponseBodyDataProductList extends TeaModel {
        /**
         * <p>The cloud services that do not have finer categories.</p>
         */
        @NameInMap("LogList")
        public java.util.List<ListDeliveryResponseBodyDataProductListLogList> logList;

        /**
         * <p>The list of logs that have categories. For example, Security Center has groups such as host and network. The group information is the key, and the logs contained in the group are the value.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;key&quot;:[{&quot;LogCode&quot;:&quot;cloud_siem_config_log&quot;,&quot;LogName&quot;:&quot;audit log&quot;,&quot;LogNameEn&quot;:&quot;audit log&quot;,&quot;LogNameKey&quot;:&quot;${sas.cloudsiem.prod.cloud_siem_aegis_crack_from_beaver}&quot;,&quot;Status&quot;:true,&quot;CanOperateOrNot&quot;:true,&quot;Topic&quot;:&quot;sas_login_event&quot;,&quot;ExtraParameters&quot;:[{&quot;Key&quot;:&quot;flag&quot;,&quot;Value&quot;:&quot;value&quot;}]}]}</p>
         */
        @NameInMap("LogMap")
        public java.util.Map<String, java.util.List<DataProductListLogMapValue>> logMap;

        /**
         * <p>The code of the cloud service. Valid values:</p>
         * <ul>
         * <li>qcloud_waf</li>
         * <li>qlcoud_cfw</li>
         * <li>hcloud_waf</li>
         * <li>hcloud_cfw</li>
         * <li>ddos</li>
         * <li>sas</li>
         * <li>cfw</li>
         * <li>config</li>
         * <li>csk</li>
         * <li>fc</li>
         * <li>rds</li>
         * <li>nas</li>
         * <li>apigateway</li>
         * <li>cdn</li>
         * <li>mongodb</li>
         * <li>eip</li>
         * <li>slb</li>
         * <li>vpc</li>
         * <li>actiontrail</li>
         * <li>waf</li>
         * <li>bastionhost</li>
         * <li>oss</li>
         * <li>polardb</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>sas</p>
         */
        @NameInMap("ProductCode")
        public String productCode;

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated and can be ignored.</p>
         * 
         * <strong>example:</strong>
         * <p>Security Center</p>
         */
        @NameInMap("ProductName")
        public String productName;

        public static ListDeliveryResponseBodyDataProductList build(java.util.Map<String, ?> map) throws Exception {
            ListDeliveryResponseBodyDataProductList self = new ListDeliveryResponseBodyDataProductList();
            return TeaModel.build(map, self);
        }

        public ListDeliveryResponseBodyDataProductList setLogList(java.util.List<ListDeliveryResponseBodyDataProductListLogList> logList) {
            this.logList = logList;
            return this;
        }
        public java.util.List<ListDeliveryResponseBodyDataProductListLogList> getLogList() {
            return this.logList;
        }

        public ListDeliveryResponseBodyDataProductList setLogMap(java.util.Map<String, java.util.List<DataProductListLogMapValue>> logMap) {
            this.logMap = logMap;
            return this;
        }
        public java.util.Map<String, java.util.List<DataProductListLogMapValue>> getLogMap() {
            return this.logMap;
        }

        public ListDeliveryResponseBodyDataProductList setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

        public ListDeliveryResponseBodyDataProductList setProductName(String productName) {
            this.productName = productName;
            return this;
        }
        public String getProductName() {
            return this.productName;
        }

    }

    public static class ListDeliveryResponseBodyData extends TeaModel {
        /**
         * <p>The URL for dashboard display on the Log Analysis page.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://sls4service.console.aliyun.com/lognext/project/aliyun-cloudsiem-data-127608589417****-cn-shanghai">https://sls4service.console.aliyun.com/lognext/project/aliyun-cloudsiem-data-127608589417****-cn-shanghai</a>
         * /dashboard/cloud-siem?isShare=true&amp;hideTopbar=true&amp;hideSidebar=true&amp;ignoreTabLocalStorage=true</p>
         */
        @NameInMap("DashboardUrl")
        public String dashboardUrl;

        /**
         * <p>Specifies whether to display the delivery switch. Default value: true. Valid values:</p>
         * <ul>
         * <li>true: Display the delivery switch.</li>
         * <li>false: Hide the delivery switch.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DisplaySwitchOrNot")
        public Boolean displaySwitchOrNot;

        /**
         * <p>The name of the user-side Logstore for Threat Analysis. Format: cloud_siem.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud-siem</p>
         */
        @NameInMap("LogStoreName")
        public String logStoreName;

        /**
         * <p>The list of products.</p>
         */
        @NameInMap("ProductList")
        public java.util.List<ListDeliveryResponseBodyDataProductList> productList;

        /**
         * <p>The name of the user-side Simple Log Service project for Threat Analysis. Format: aliyun-cloudsiem-data-${aliUid}-${region}.</p>
         * 
         * <strong>example:</strong>
         * <p>aliyun-cloudsiem-data-127608589417****-cn-shanghai</p>
         */
        @NameInMap("ProjectName")
        public String projectName;

        /**
         * <p>The URL for query and analysis on the Log Analysis page.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://sls4service.console.aliyun.com/lognext/project/aliyun-cloudsiem-data-127608589417****-cn-shanghai">https://sls4service.console.aliyun.com/lognext/project/aliyun-cloudsiem-data-127608589417****-cn-shanghai</a>
         * /logsearch/cloud-siem?isShare=true&amp;hideTopbar=true&amp;hideSidebar=true&amp;ignoreTabLocalStorage=true</p>
         */
        @NameInMap("SearchUrl")
        public String searchUrl;

        public static ListDeliveryResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListDeliveryResponseBodyData self = new ListDeliveryResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListDeliveryResponseBodyData setDashboardUrl(String dashboardUrl) {
            this.dashboardUrl = dashboardUrl;
            return this;
        }
        public String getDashboardUrl() {
            return this.dashboardUrl;
        }

        public ListDeliveryResponseBodyData setDisplaySwitchOrNot(Boolean displaySwitchOrNot) {
            this.displaySwitchOrNot = displaySwitchOrNot;
            return this;
        }
        public Boolean getDisplaySwitchOrNot() {
            return this.displaySwitchOrNot;
        }

        public ListDeliveryResponseBodyData setLogStoreName(String logStoreName) {
            this.logStoreName = logStoreName;
            return this;
        }
        public String getLogStoreName() {
            return this.logStoreName;
        }

        public ListDeliveryResponseBodyData setProductList(java.util.List<ListDeliveryResponseBodyDataProductList> productList) {
            this.productList = productList;
            return this;
        }
        public java.util.List<ListDeliveryResponseBodyDataProductList> getProductList() {
            return this.productList;
        }

        public ListDeliveryResponseBodyData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public ListDeliveryResponseBodyData setSearchUrl(String searchUrl) {
            this.searchUrl = searchUrl;
            return this;
        }
        public String getSearchUrl() {
            return this.searchUrl;
        }

    }

}
