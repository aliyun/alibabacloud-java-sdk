// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class ListIncidentInvestigationsResponseBody extends TeaModel {
    /**
     * <p>The list of AI investigation records for the current incident.</p>
     */
    @NameInMap("IncidentInvestigations")
    public java.util.List<ListIncidentInvestigationsResponseBodyIncidentInvestigations> incidentInvestigations;

    /**
     * <p>The reserved field for the number of entries per page. The current operation does not paginate based on this field, and the returned value may be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The reserved token for the next page. The current operation does not support pagination based on this token, and the returned value may be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAAASLVeIxed4466E0LVmGkzwS6hJKd9DGVGMDRM6Lu****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the request. You can use this ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>4A15D31E-B38B-5F7F-8DC0-1C74408875AA</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListIncidentInvestigationsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentInvestigationsResponseBody self = new ListIncidentInvestigationsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIncidentInvestigationsResponseBody setIncidentInvestigations(java.util.List<ListIncidentInvestigationsResponseBodyIncidentInvestigations> incidentInvestigations) {
        this.incidentInvestigations = incidentInvestigations;
        return this;
    }
    public java.util.List<ListIncidentInvestigationsResponseBodyIncidentInvestigations> getIncidentInvestigations() {
        return this.incidentInvestigations;
    }

    public ListIncidentInvestigationsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListIncidentInvestigationsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListIncidentInvestigationsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListIncidentInvestigationsResponseBodyIncidentInvestigations extends TeaModel {
        /**
         * <p>The name of the alert that triggered the current AI investigation.</p>
         * 
         * <strong>example:</strong>
         * <p>Webshell alert</p>
         */
        @NameInMap("IncidentInvestigationAlertName")
        public String incidentInvestigationAlertName;

        /**
         * <p>The evaluation conclusion provided by AI based on the investigation results.</p>
         * 
         * <strong>example:</strong>
         * <p>The existing evidence is insufficient to confirm whether the attack chain is complete. Supplement the associated logs for further analysis</p>
         */
        @NameInMap("IncidentInvestigationConclusion")
        public String incidentInvestigationConclusion;

        /**
         * <p>The display ID of the investigation report. You can pass this value as IncidentInvestigationDisplayId to the GetIncidentInvestigation operation to query the report details.</p>
         * 
         * <strong>example:</strong>
         * <p>755616bb5d63046c1e4f62ea872a****</p>
         */
        @NameInMap("IncidentInvestigationDisplayId")
        public String incidentInvestigationDisplayId;

        /**
         * <p>The end time of the AI investigation. The value is a UNIX timestamp in seconds. If the execution end time is not recorded, the last update time of the investigation record is used. If neither is available, the value is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>1786195753</p>
         */
        @NameInMap("IncidentInvestigationEndTime")
        public Long incidentInvestigationEndTime;

        /**
         * <p>The unique identifier of the investigation report. You can pass this value as IncidentInvestigationId to the GetIncidentInvestigation operation to query the report details.</p>
         * 
         * <strong>example:</strong>
         * <p>951a6a0b-14c7-4332-ace6-bff21c******</p>
         */
        @NameInMap("IncidentInvestigationId")
        public String incidentInvestigationId;

        /**
         * <p>The start time of the AI investigation. The value is a UNIX timestamp in seconds. If the execution start time is not recorded, the creation time of the investigation record is used. If neither is available, the value is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>1786195533</p>
         */
        @NameInMap("IncidentInvestigationStartTime")
        public Long incidentInvestigationStartTime;

        /**
         * <p>The evaluation category of the investigation report. Valid values: real_attack: real attack. blocked: blocked risk. false_positive: suspected false positive. insufficient_information_to_evaluate: insufficient information to evaluate.</p>
         * 
         * <strong>example:</strong>
         * <p>insufficient_information_to_evaluate</p>
         */
        @NameInMap("IncidentInvestigationStatus")
        public String incidentInvestigationStatus;

        /**
         * <p>The summary of the investigation report, which outlines the incident clues and analysis results.</p>
         * 
         * <strong>example:</strong>
         * <p>A suspicious file was detected, and the existing evidence is insufficient to confirm whether the attack was successful</p>
         */
        @NameInMap("IncidentInvestigationSummary")
        public String incidentInvestigationSummary;

        /**
         * <p>The unique identifier of the incident to which the investigation record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>85ea4241-798f-4684-a876-65d4f0c3****</p>
         */
        @NameInMap("IncidentUuid")
        public String incidentUuid;

        public static ListIncidentInvestigationsResponseBodyIncidentInvestigations build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentInvestigationsResponseBodyIncidentInvestigations self = new ListIncidentInvestigationsResponseBodyIncidentInvestigations();
            return TeaModel.build(map, self);
        }

        public ListIncidentInvestigationsResponseBodyIncidentInvestigations setIncidentInvestigationAlertName(String incidentInvestigationAlertName) {
            this.incidentInvestigationAlertName = incidentInvestigationAlertName;
            return this;
        }
        public String getIncidentInvestigationAlertName() {
            return this.incidentInvestigationAlertName;
        }

        public ListIncidentInvestigationsResponseBodyIncidentInvestigations setIncidentInvestigationConclusion(String incidentInvestigationConclusion) {
            this.incidentInvestigationConclusion = incidentInvestigationConclusion;
            return this;
        }
        public String getIncidentInvestigationConclusion() {
            return this.incidentInvestigationConclusion;
        }

        public ListIncidentInvestigationsResponseBodyIncidentInvestigations setIncidentInvestigationDisplayId(String incidentInvestigationDisplayId) {
            this.incidentInvestigationDisplayId = incidentInvestigationDisplayId;
            return this;
        }
        public String getIncidentInvestigationDisplayId() {
            return this.incidentInvestigationDisplayId;
        }

        public ListIncidentInvestigationsResponseBodyIncidentInvestigations setIncidentInvestigationEndTime(Long incidentInvestigationEndTime) {
            this.incidentInvestigationEndTime = incidentInvestigationEndTime;
            return this;
        }
        public Long getIncidentInvestigationEndTime() {
            return this.incidentInvestigationEndTime;
        }

        public ListIncidentInvestigationsResponseBodyIncidentInvestigations setIncidentInvestigationId(String incidentInvestigationId) {
            this.incidentInvestigationId = incidentInvestigationId;
            return this;
        }
        public String getIncidentInvestigationId() {
            return this.incidentInvestigationId;
        }

        public ListIncidentInvestigationsResponseBodyIncidentInvestigations setIncidentInvestigationStartTime(Long incidentInvestigationStartTime) {
            this.incidentInvestigationStartTime = incidentInvestigationStartTime;
            return this;
        }
        public Long getIncidentInvestigationStartTime() {
            return this.incidentInvestigationStartTime;
        }

        public ListIncidentInvestigationsResponseBodyIncidentInvestigations setIncidentInvestigationStatus(String incidentInvestigationStatus) {
            this.incidentInvestigationStatus = incidentInvestigationStatus;
            return this;
        }
        public String getIncidentInvestigationStatus() {
            return this.incidentInvestigationStatus;
        }

        public ListIncidentInvestigationsResponseBodyIncidentInvestigations setIncidentInvestigationSummary(String incidentInvestigationSummary) {
            this.incidentInvestigationSummary = incidentInvestigationSummary;
            return this;
        }
        public String getIncidentInvestigationSummary() {
            return this.incidentInvestigationSummary;
        }

        public ListIncidentInvestigationsResponseBodyIncidentInvestigations setIncidentUuid(String incidentUuid) {
            this.incidentUuid = incidentUuid;
            return this;
        }
        public String getIncidentUuid() {
            return this.incidentUuid;
        }

    }

}
