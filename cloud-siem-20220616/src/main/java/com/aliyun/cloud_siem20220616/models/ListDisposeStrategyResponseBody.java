// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20220616.models;

import com.aliyun.tea.*;

public class ListDisposeStrategyResponseBody extends TeaModel {
    /**
     * <p>The request status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>The data returned in the response.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;PageInfo&quot;: {
     *     &quot;CurrentPage&quot;: 1,
     *     &quot;PageSize&quot;: 10,
     *     &quot;TotalCount&quot;: 100
     *   },
     *   &quot;ResponseData&quot;: [
     *     {
     *       &quot;Id&quot;: 123,
     *       &quot;GmtCreate&quot;: &quot;2021-01-06 16:37:29&quot;,
     *       &quot;GmtModified&quot;: &quot;2021-01-06 16:37:29&quot;,
     *       &quot;Aliuid&quot;: 0,
     *       &quot;SubAliuid&quot;: 0,
     *       &quot;IncidentName&quot;: &quot;Multiple type of alerts, including Miner Network, Command line download and run malicious files, Backdoor Process, etc&quot;,
     *       &quot;Scope&quot;: [
     *         &quot;[{ aliUid: 176618589410**** }]&quot;
     *       ],
     *       &quot;IncidentUuid&quot;: &quot;85ea4241-798f-4684-a876-65d4f0c3****&quot;,
     *       &quot;AlertUuid&quot;: &quot;sas_71e24437d2797ce8fc59692905a4****&quot;,
     *       &quot;SophonTaskId&quot;: &quot;577bbf90-a770-44a7-8154-586aa2d3****&quot;,
     *       &quot;PlaybookName&quot;: &quot;WafBlockIP&quot;,
     *       &quot;PlaybookUuid&quot;: &quot;system_aliyun_clb_process_book&quot;,
     *       &quot;PlaybookType&quot;: &quot;system&quot;,
     *       &quot;TaskUrl&quot;: &quot;{&quot;playbookUuid&quot;:&quot;system_aliyun_aegis_stop_container_book&quot;,&quot;requestUuid&quot;:&quot;e8924356-448b-4301-aee9-<em><strong><strong><strong>&quot;}&quot;,
     *       &quot;EntityId&quot;: 123456789,
     *       &quot;Entity&quot;: [
     *         &quot;[{&quot;ip&quot;:&quot;1.1.XX.XX&quot;}]&quot;
     *       ],
     *       &quot;EntityType&quot;: &quot;ip&quot;,
     *       &quot;TaskParam&quot;: &quot;{\n      &quot;file&quot;: {\n            &quot;op_code&quot;: &quot;2&quot;,\n            &quot;file_path&quot;: &quot;/root/alert0913/a886.jsp&quot;,\n            &quot;entity_type&quot;: &quot;file&quot;,\n            &quot;entity_name&quot;: &quot;a886.jsp&quot;,\n            &quot;file_name&quot;: &quot;a886.jsp&quot;,\n            &quot;file_owner&quot;: &quot;USER:,GROUP:&quot;,\n            &quot;hash_value&quot;: &quot;5def10c9a4287d0920d86b42420b20b0&quot;,\n            &quot;op_level&quot;: &quot;2&quot;,\n            &quot;entity_id&quot;: &quot;/root/alert0913/a886.jsp&quot;,\n            &quot;host_uuid&quot;: {\n                  &quot;entity_type&quot;: &quot;host&quot;,\n                  &quot;entity_name&quot;: &quot;N/A&quot;,\n                  &quot;is_comprised&quot;: &quot;1&quot;,\n                  &quot;os_type&quot;: &quot;linux&quot;,\n                  &quot;entity_id&quot;: &quot;5f58ef67-8803-4314-8d67-c87dc92b</strong></strong>&quot;,\n                  &quot;host_uuid&quot;: &quot;5f58ef67-8803-4314-8d67-c87dc92b</strong></em><em>&quot;,\n                  &quot;host_name&quot;: &quot;N/A&quot;\n            },\n            &quot;malware_type&quot;: &quot;${aliyun.siem.sas.alert_tag.webshell}&quot;\n      },\n      &quot;_sys_siem&quot;: {\n            &quot;cloudCode&quot;: &quot;aliyun&quot;,\n            &quot;alertId&quot;: &quot;89416745494</em><em><strong>&quot;\n      },\n      &quot;scope&quot;: [\n            {\n                  &quot;aliUid&quot;: 1766185894104</strong></em>*\n            }\n      ]\n}&quot;,
     *       &quot;ErrorMessage&quot;: &quot;DisposalEntity failed which description is Aegis Quarantine File , return_info failed which description is Check Aegis Process Result , [ERROR DETAIL] *******.php:file not found&quot;,
     *       &quot;FinishTime&quot;: &quot;2021-08-10 21:34:07&quot;,
     *       &quot;EffectiveStatus&quot;: 0,
     *       &quot;Status&quot;: 10,
     *       &quot;AlertName&quot;: &quot;Try SNMP weak password&quot;,
     *       &quot;ErrorCode&quot;: &quot;python.Internal.Params&quot;
     *     }
     *   ],
     *   &quot;Groups&quot;: [
     *     {
     *       &quot;GroupBy&quot;: &quot;Strategy&quot;,
     *       &quot;GroupKey&quot;: &quot;fedcba9876543210fedcba9876543210&quot;,
     *       &quot;GroupName&quot;: &quot;Automatic response rule&quot;,
     *       &quot;TotalCount&quot;: 10,
     *       &quot;SuccessCount&quot;: 6,
     *       &quot;RunningCount&quot;: 2,
     *       &quot;FailedCount&quot;: 2,
     *       &quot;FirstOccurrenceTime&quot;: 0,
     *       &quot;LastOccurrenceTime&quot;: 0,
     *       &quot;LatestModifiedTime&quot;: 0,
     *       &quot;GroupTitle&quot;: &quot;Automatic response rule&quot;,
     *       &quot;GroupMeta&quot;: {
     *         &quot;GroupInfo&quot;: &quot;{&quot;entityType&quot;:&quot;process&quot;}&quot;
     *       }
     *     }
     *   ]
     * }</p>
     */
    @NameInMap("Data")
    public ListDisposeStrategyResponseBodyData data;

    /**
     * <p>The message returned for the request.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9AAA9ED9-78F4-5021-86DC-D51C7511****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li>true: Successful.</li>
     * <li>false: Failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListDisposeStrategyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDisposeStrategyResponseBody self = new ListDisposeStrategyResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDisposeStrategyResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public ListDisposeStrategyResponseBody setData(ListDisposeStrategyResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListDisposeStrategyResponseBodyData getData() {
        return this.data;
    }

    public ListDisposeStrategyResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListDisposeStrategyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListDisposeStrategyResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListDisposeStrategyResponseBodyDataGroupsGroupMeta extends TeaModel {
        /**
         * <p>The information about the group.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;entityType&quot;:&quot;process&quot;}</p>
         */
        @NameInMap("GroupInfo")
        public Object groupInfo;

        public static ListDisposeStrategyResponseBodyDataGroupsGroupMeta build(java.util.Map<String, ?> map) throws Exception {
            ListDisposeStrategyResponseBodyDataGroupsGroupMeta self = new ListDisposeStrategyResponseBodyDataGroupsGroupMeta();
            return TeaModel.build(map, self);
        }

        public ListDisposeStrategyResponseBodyDataGroupsGroupMeta setGroupInfo(Object groupInfo) {
            this.groupInfo = groupInfo;
            return this;
        }
        public Object getGroupInfo() {
            return this.groupInfo;
        }

    }

    public static class ListDisposeStrategyResponseBodyDataGroups extends TeaModel {
        /**
         * <p>The number of failed handling records in the group.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("FailedCount")
        public Long failedCount;

        /**
         * <p>The first occurrence time of the handling records in the group. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("FirstOccurrenceTime")
        public Long firstOccurrenceTime;

        /**
         * <p>The grouping dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>Strategy</p>
         */
        @NameInMap("GroupBy")
        public String groupBy;

        /**
         * <p>The grouping key.</p>
         * 
         * <strong>example:</strong>
         * <p>fedcba9876543210fedcba9876543210</p>
         */
        @NameInMap("GroupKey")
        public String groupKey;

        /**
         * <p>The metadata of the group.</p>
         */
        @NameInMap("GroupMeta")
        public ListDisposeStrategyResponseBodyDataGroupsGroupMeta groupMeta;

        /**
         * <p>The name of the response record group.</p>
         * 
         * <strong>example:</strong>
         * <p>Automatic response rule</p>
         */
        @NameInMap("GroupName")
        public String groupName;

        /**
         * <p>The title of the group.</p>
         * 
         * <strong>example:</strong>
         * <p>Automatic response rule</p>
         */
        @NameInMap("GroupTitle")
        public String groupTitle;

        /**
         * <p>The last occurrence time of the handling records in the group. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("LastOccurrenceTime")
        public Long lastOccurrenceTime;

        /**
         * <p>The latest modification time of the handling records in the group. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("LatestModifiedTime")
        public Long latestModifiedTime;

        /**
         * <p>The number of running response records in the group.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("RunningCount")
        public Long runningCount;

        /**
         * <p>The number of successful response records in the group.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("SuccessCount")
        public Long successCount;

        /**
         * <p>The total number of response records in the group.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TotalCount")
        public Long totalCount;

        public static ListDisposeStrategyResponseBodyDataGroups build(java.util.Map<String, ?> map) throws Exception {
            ListDisposeStrategyResponseBodyDataGroups self = new ListDisposeStrategyResponseBodyDataGroups();
            return TeaModel.build(map, self);
        }

        public ListDisposeStrategyResponseBodyDataGroups setFailedCount(Long failedCount) {
            this.failedCount = failedCount;
            return this;
        }
        public Long getFailedCount() {
            return this.failedCount;
        }

        public ListDisposeStrategyResponseBodyDataGroups setFirstOccurrenceTime(Long firstOccurrenceTime) {
            this.firstOccurrenceTime = firstOccurrenceTime;
            return this;
        }
        public Long getFirstOccurrenceTime() {
            return this.firstOccurrenceTime;
        }

        public ListDisposeStrategyResponseBodyDataGroups setGroupBy(String groupBy) {
            this.groupBy = groupBy;
            return this;
        }
        public String getGroupBy() {
            return this.groupBy;
        }

        public ListDisposeStrategyResponseBodyDataGroups setGroupKey(String groupKey) {
            this.groupKey = groupKey;
            return this;
        }
        public String getGroupKey() {
            return this.groupKey;
        }

        public ListDisposeStrategyResponseBodyDataGroups setGroupMeta(ListDisposeStrategyResponseBodyDataGroupsGroupMeta groupMeta) {
            this.groupMeta = groupMeta;
            return this;
        }
        public ListDisposeStrategyResponseBodyDataGroupsGroupMeta getGroupMeta() {
            return this.groupMeta;
        }

        public ListDisposeStrategyResponseBodyDataGroups setGroupName(String groupName) {
            this.groupName = groupName;
            return this;
        }
        public String getGroupName() {
            return this.groupName;
        }

        public ListDisposeStrategyResponseBodyDataGroups setGroupTitle(String groupTitle) {
            this.groupTitle = groupTitle;
            return this;
        }
        public String getGroupTitle() {
            return this.groupTitle;
        }

        public ListDisposeStrategyResponseBodyDataGroups setLastOccurrenceTime(Long lastOccurrenceTime) {
            this.lastOccurrenceTime = lastOccurrenceTime;
            return this;
        }
        public Long getLastOccurrenceTime() {
            return this.lastOccurrenceTime;
        }

        public ListDisposeStrategyResponseBodyDataGroups setLatestModifiedTime(Long latestModifiedTime) {
            this.latestModifiedTime = latestModifiedTime;
            return this;
        }
        public Long getLatestModifiedTime() {
            return this.latestModifiedTime;
        }

        public ListDisposeStrategyResponseBodyDataGroups setRunningCount(Long runningCount) {
            this.runningCount = runningCount;
            return this;
        }
        public Long getRunningCount() {
            return this.runningCount;
        }

        public ListDisposeStrategyResponseBodyDataGroups setSuccessCount(Long successCount) {
            this.successCount = successCount;
            return this;
        }
        public Long getSuccessCount() {
            return this.successCount;
        }

        public ListDisposeStrategyResponseBodyDataGroups setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

    public static class ListDisposeStrategyResponseBodyDataPageInfo extends TeaModel {
        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("TotalCount")
        public Long totalCount;

        public static ListDisposeStrategyResponseBodyDataPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListDisposeStrategyResponseBodyDataPageInfo self = new ListDisposeStrategyResponseBodyDataPageInfo();
            return TeaModel.build(map, self);
        }

        public ListDisposeStrategyResponseBodyDataPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public ListDisposeStrategyResponseBodyDataPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListDisposeStrategyResponseBodyDataPageInfo setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

    public static class ListDisposeStrategyResponseBodyDataResponseData extends TeaModel {
        /**
         * <p>The name of the associated alert.</p>
         * 
         * <strong>example:</strong>
         * <p>Try SNMP weak password</p>
         */
        @NameInMap("AlertName")
        public String alertName;

        /**
         * <p>The UUID of the alert.</p>
         * 
         * <strong>example:</strong>
         * <p>sas_71e24437d2797ce8fc59692905a4****</p>
         */
        @NameInMap("AlertUuid")
        public String alertUuid;

        /**
         * <p>The ID of the primary account associated with the policy in Security Information and Event Management (SIEM).</p>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        @NameInMap("Aliuid")
        public Long aliuid;

        /**
         * <p>The policy status. Valid values:</p>
         * <ul>
         * <li>0: Invalid.</li>
         * <li>1: Valid.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("EffectiveStatus")
        public Integer effectiveStatus;

        /**
         * <p>The entity details in JSON array format.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;ip&quot;:&quot;1.1.1.1&quot;}]</p>
         */
        @NameInMap("Entity")
        public java.util.List<?> entity;

        /**
         * <p>The entity ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789</p>
         */
        @NameInMap("EntityId")
        public Long entityId;

        /**
         * <p>The entity type. Valid values:</p>
         * <ul>
         * <li>ip: IP address.</li>
         * <li>process: Process.</li>
         * <li>file: File.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ip</p>
         */
        @NameInMap("EntityType")
        public String entityType;

        /**
         * <p>The error code of the response task.</p>
         * 
         * <strong>example:</strong>
         * <p>python.Internal.Params</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The failure summary of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>DisposalEntity failed which description is Aegis Quarantine File , return_info failed which description is Check Aegis Process Result , [ERROR DETAIL] *******.php:file not found</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The end time of the task. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-08-10 21:34:07</p>
         */
        @NameInMap("FinishTime")
        public String finishTime;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-01-06 16:37:29</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The modification time.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-01-06 16:37:29</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The policy ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The incident name.</p>
         * 
         * <strong>example:</strong>
         * <p>Multiple type of alerts, including Miner Network, Command line download and run malicious files, Backdoor Process, etc</p>
         */
        @NameInMap("IncidentName")
        public String incidentName;

        /**
         * <p>The globally unique identifier (UUID) of the incident.</p>
         * 
         * <strong>example:</strong>
         * <p>85ea4241-798f-4684-a876-65d4f0c3****</p>
         */
        @NameInMap("IncidentUuid")
        public String incidentUuid;

        /**
         * <p>The unique name of the playbook.</p>
         * 
         * <strong>example:</strong>
         * <p>WafBlockIP</p>
         */
        @NameInMap("PlaybookName")
        public String playbookName;

        /**
         * <p>The playbook type. Valid values:</p>
         * <ul>
         * <li>system: Manual response.</li>
         * <li>custom: Event-triggered playbook.</li>
         * <li>custom_alert: Alert-triggered playbook.</li>
         * <li>soar-manual: Manually run playbook.</li>
         * <li>soar-mdr: MDR-run playbook.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>system</p>
         */
        @NameInMap("PlaybookType")
        public String playbookType;

        /**
         * <p>The UUID of the playbook.</p>
         * 
         * <strong>example:</strong>
         * <p>system_aliyun_clb_process_book</p>
         */
        @NameInMap("PlaybookUuid")
        public String playbookUuid;

        /**
         * <p>The response scope.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;[{ aliUid: 176618589410**** }]&quot;]</p>
         */
        @NameInMap("Scope")
        public java.util.List<?> scope;

        /**
         * <p>The ID of the Security Orchestration, Automation, and Response (SOAR) response policy.</p>
         * 
         * <strong>example:</strong>
         * <p>577bbf90-a770-44a7-8154-586aa2d3****</p>
         */
        @NameInMap("SophonTaskId")
        public String sophonTaskId;

        /**
         * <p>The playbook invocation status. Valid values:</p>
         * <ul>
         * <li>200: Successful.</li>
         * <li>10: Deleted.</li>
         * <li>5: Failed.</li>
         * <li>0: Initial status.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The ID of the Alibaba Cloud account that configured the policy.</p>
         * 
         * <strong>example:</strong>
         * <p>176555323***</p>
         */
        @NameInMap("SubAliuid")
        public Long subAliuid;

        /**
         * <p>The parameters used to trigger the playbook in JSON format.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *       &quot;file&quot;: {
         *             &quot;op_code&quot;: &quot;2&quot;,
         *             &quot;file_path&quot;: &quot;/root/alert0913/a886.jsp&quot;,
         *             &quot;entity_type&quot;: &quot;file&quot;,
         *             &quot;entity_name&quot;: &quot;a886.jsp&quot;,
         *             &quot;file_name&quot;: &quot;a886.jsp&quot;,
         *             &quot;file_owner&quot;: &quot;USER:,GROUP:&quot;,
         *             &quot;hash_value&quot;: &quot;5def10c9a4287d0920d86b42420b20b0&quot;,
         *             &quot;op_level&quot;: &quot;2&quot;,
         *             &quot;entity_id&quot;: &quot;/root/alert0913/a886.jsp&quot;,
         *             &quot;host_uuid&quot;: {
         *                   &quot;entity_type&quot;: &quot;host&quot;,
         *                   &quot;entity_name&quot;: &quot;N/A&quot;,
         *                   &quot;is_comprised&quot;: &quot;1&quot;,
         *                   &quot;os_type&quot;: &quot;linux&quot;,
         *                   &quot;entity_id&quot;: &quot;5f58ef67-8803-4314-8d67-c87dc92b****&quot;,
         *                   &quot;host_uuid&quot;: &quot;5f58ef67-8803-4314-8d67-c87dc92b****&quot;,
         *                   &quot;host_name&quot;: &quot;N/A&quot;
         *             },
         *             &quot;malware_type&quot;: &quot;${aliyun.siem.sas.alert_tag.webshell}&quot;
         *       },
         *       &quot;_sys_siem&quot;: {
         *             &quot;cloudCode&quot;: &quot;aliyun&quot;,
         *             &quot;alertId&quot;: &quot;89416745494****&quot;
         *       },
         *       &quot;scope&quot;: [
         *             {
         *                   &quot;aliUid&quot;: 1766185894104****
         *             }
         *       ]
         * }</p>
         */
        @NameInMap("TaskParam")
        public String taskParam;

        /**
         * <p>The playbook URL.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;playbookUuid&quot;:&quot;system_aliyun_aegis_stop_container_book&quot;,&quot;requestUuid&quot;:&quot;e8924356-448b-4301-aee9-*******&quot;}</p>
         */
        @NameInMap("TaskUrl")
        public String taskUrl;

        public static ListDisposeStrategyResponseBodyDataResponseData build(java.util.Map<String, ?> map) throws Exception {
            ListDisposeStrategyResponseBodyDataResponseData self = new ListDisposeStrategyResponseBodyDataResponseData();
            return TeaModel.build(map, self);
        }

        public ListDisposeStrategyResponseBodyDataResponseData setAlertName(String alertName) {
            this.alertName = alertName;
            return this;
        }
        public String getAlertName() {
            return this.alertName;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setAlertUuid(String alertUuid) {
            this.alertUuid = alertUuid;
            return this;
        }
        public String getAlertUuid() {
            return this.alertUuid;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setAliuid(Long aliuid) {
            this.aliuid = aliuid;
            return this;
        }
        public Long getAliuid() {
            return this.aliuid;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setEffectiveStatus(Integer effectiveStatus) {
            this.effectiveStatus = effectiveStatus;
            return this;
        }
        public Integer getEffectiveStatus() {
            return this.effectiveStatus;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setEntity(java.util.List<?> entity) {
            this.entity = entity;
            return this;
        }
        public java.util.List<?> getEntity() {
            return this.entity;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setEntityId(Long entityId) {
            this.entityId = entityId;
            return this;
        }
        public Long getEntityId() {
            return this.entityId;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setEntityType(String entityType) {
            this.entityType = entityType;
            return this;
        }
        public String getEntityType() {
            return this.entityType;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setFinishTime(String finishTime) {
            this.finishTime = finishTime;
            return this;
        }
        public String getFinishTime() {
            return this.finishTime;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setIncidentName(String incidentName) {
            this.incidentName = incidentName;
            return this;
        }
        public String getIncidentName() {
            return this.incidentName;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setIncidentUuid(String incidentUuid) {
            this.incidentUuid = incidentUuid;
            return this;
        }
        public String getIncidentUuid() {
            return this.incidentUuid;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setPlaybookName(String playbookName) {
            this.playbookName = playbookName;
            return this;
        }
        public String getPlaybookName() {
            return this.playbookName;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setPlaybookType(String playbookType) {
            this.playbookType = playbookType;
            return this;
        }
        public String getPlaybookType() {
            return this.playbookType;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setPlaybookUuid(String playbookUuid) {
            this.playbookUuid = playbookUuid;
            return this;
        }
        public String getPlaybookUuid() {
            return this.playbookUuid;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setScope(java.util.List<?> scope) {
            this.scope = scope;
            return this;
        }
        public java.util.List<?> getScope() {
            return this.scope;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setSophonTaskId(String sophonTaskId) {
            this.sophonTaskId = sophonTaskId;
            return this;
        }
        public String getSophonTaskId() {
            return this.sophonTaskId;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setSubAliuid(Long subAliuid) {
            this.subAliuid = subAliuid;
            return this;
        }
        public Long getSubAliuid() {
            return this.subAliuid;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setTaskParam(String taskParam) {
            this.taskParam = taskParam;
            return this;
        }
        public String getTaskParam() {
            return this.taskParam;
        }

        public ListDisposeStrategyResponseBodyDataResponseData setTaskUrl(String taskUrl) {
            this.taskUrl = taskUrl;
            return this;
        }
        public String getTaskUrl() {
            return this.taskUrl;
        }

    }

    public static class ListDisposeStrategyResponseBodyData extends TeaModel {
        /**
         * <p>The list of response record groups.</p>
         */
        @NameInMap("Groups")
        public java.util.List<ListDisposeStrategyResponseBodyDataGroups> groups;

        /**
         * <p>The pagination information.</p>
         */
        @NameInMap("PageInfo")
        public ListDisposeStrategyResponseBodyDataPageInfo pageInfo;

        /**
         * <p>The detailed data.</p>
         */
        @NameInMap("ResponseData")
        public java.util.List<ListDisposeStrategyResponseBodyDataResponseData> responseData;

        public static ListDisposeStrategyResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListDisposeStrategyResponseBodyData self = new ListDisposeStrategyResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListDisposeStrategyResponseBodyData setGroups(java.util.List<ListDisposeStrategyResponseBodyDataGroups> groups) {
            this.groups = groups;
            return this;
        }
        public java.util.List<ListDisposeStrategyResponseBodyDataGroups> getGroups() {
            return this.groups;
        }

        public ListDisposeStrategyResponseBodyData setPageInfo(ListDisposeStrategyResponseBodyDataPageInfo pageInfo) {
            this.pageInfo = pageInfo;
            return this;
        }
        public ListDisposeStrategyResponseBodyDataPageInfo getPageInfo() {
            return this.pageInfo;
        }

        public ListDisposeStrategyResponseBodyData setResponseData(java.util.List<ListDisposeStrategyResponseBodyDataResponseData> responseData) {
            this.responseData = responseData;
            return this;
        }
        public java.util.List<ListDisposeStrategyResponseBodyDataResponseData> getResponseData() {
            return this.responseData;
        }

    }

}
