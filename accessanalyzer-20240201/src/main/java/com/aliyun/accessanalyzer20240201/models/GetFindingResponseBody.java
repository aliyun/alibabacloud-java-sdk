// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetFindingResponseBody extends TeaModel {
    /**
     * <p>The finding information.</p>
     */
    @NameInMap("Finding")
    public GetFindingResponseBodyFinding finding;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>DF8CE4A2-E2E8-57B5-B675-2E30416E9385</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetFindingResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetFindingResponseBody self = new GetFindingResponseBody();
        return TeaModel.build(map, self);
    }

    public GetFindingResponseBody setFinding(GetFindingResponseBodyFinding finding) {
        this.finding = finding;
        return this;
    }
    public GetFindingResponseBodyFinding getFinding() {
        return this.finding;
    }

    public GetFindingResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetailAccessPointDetail extends TeaModel {
        /**
         * <p>The ARN of the OSS access point. This field is populated when Type is set to ACCESS_POINT.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:oss:oss-cn-hangzhou:1234567890:accesspoint/my-ap</p>
         */
        @NameInMap("AccessPointArn")
        public String accessPointArn;

        public static GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetailAccessPointDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetailAccessPointDetail self = new GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetailAccessPointDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetailAccessPointDetail setAccessPointArn(String accessPointArn) {
            this.accessPointArn = accessPointArn;
            return this;
        }
        public String getAccessPointArn() {
            return this.accessPointArn;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetail extends TeaModel {
        /**
         * <p>The details of the Object Storage Service (OSS) access point.</p>
         */
        @NameInMap("AccessPointDetail")
        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetailAccessPointDetail accessPointDetail;

        /**
         * <p>The ACL type. This field is populated when Type is set to BUCKET_ACL.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLIC_READ</p>
         */
        @NameInMap("AclDetail")
        public String aclDetail;

        public static GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetail self = new GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetail setAccessPointDetail(GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetailAccessPointDetail accessPointDetail) {
            this.accessPointDetail = accessPointDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetailAccessPointDetail getAccessPointDetail() {
            return this.accessPointDetail;
        }

        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetail setAclDetail(String aclDetail) {
            this.aclDetail = aclDetail;
            return this;
        }
        public String getAclDetail() {
            return this.aclDetail;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSources extends TeaModel {
        /**
         * <p>The details of the external access source.</p>
         */
        @NameInMap("Detail")
        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetail detail;

        /**
         * <p>The type of the external access source.</p>
         * 
         * <strong>example:</strong>
         * <p>BUCKET_ACL</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSources build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSources self = new GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSources();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSources setDetail(GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetail detail) {
            this.detail = detail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSourcesDetail getDetail() {
            return this.detail;
        }

        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSources setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailExternalAccessDetail extends TeaModel {
        /**
         * <p>The list of actions that external principals are allowed to perform.</p>
         */
        @NameInMap("Action")
        public java.util.List<String> action;

        /**
         * <p>The condition key-value pairs that restrict the actions external principals are allowed to perform.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;acs:SourceIp&quot;:&quot;127.0.0.1/24&quot;}</p>
         */
        @NameInMap("Condition")
        public java.util.Map<String, String> condition;

        /**
         * <p>Indicates whether the resource is publicly accessible.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPublic")
        public Boolean isPublic;

        /**
         * <p>The information about the authorized external principals.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;RAM&quot;:&quot;*&quot;}</p>
         */
        @NameInMap("Principal")
        public java.util.Map<String, String> principal;

        /**
         * <p>The list of details about the sharing sources that allow external access.</p>
         */
        @NameInMap("Sources")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSources> sources;

        public static GetFindingResponseBodyFindingFindingDetailExternalAccessDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailExternalAccessDetail self = new GetFindingResponseBodyFindingFindingDetailExternalAccessDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetail setAction(java.util.List<String> action) {
            this.action = action;
            return this;
        }
        public java.util.List<String> getAction() {
            return this.action;
        }

        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetail setCondition(java.util.Map<String, String> condition) {
            this.condition = condition;
            return this;
        }
        public java.util.Map<String, String> getCondition() {
            return this.condition;
        }

        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetail setIsPublic(Boolean isPublic) {
            this.isPublic = isPublic;
            return this;
        }
        public Boolean getIsPublic() {
            return this.isPublic;
        }

        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetail setPrincipal(java.util.Map<String, String> principal) {
            this.principal = principal;
            return this;
        }
        public java.util.Map<String, String> getPrincipal() {
            return this.principal;
        }

        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetail setSources(java.util.List<GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSources> sources) {
            this.sources = sources;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailExternalAccessDetailSources> getSources() {
            return this.sources;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailIdentityDetail extends TeaModel {
        /**
         * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-06-01T10:00:00Z</p>
         */
        @NameInMap("CreatedTime")
        public String createdTime;

        /**
         * <p>The unique ID of the identity.</p>
         * 
         * <strong>example:</strong>
         * <p>28877424550******</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-20T15:30:00Z</p>
         */
        @NameInMap("LastActiveTime")
        public String lastActiveTime;

        public static GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailIdentityDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailIdentityDetail self = new GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailIdentityDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailIdentityDetail setCreatedTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public String getCreatedTime() {
            return this.createdTime;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailIdentityDetail setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailIdentityDetail setLastActiveTime(String lastActiveTime) {
            this.lastActiveTime = lastActiveTime;
            return this;
        }
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionDetails extends TeaModel {
        /**
         * <p>The action information of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>oss:GetObject</p>
         */
        @NameInMap("ActionName")
        public String actionName;

        /**
         * <p>Indicates whether the action is a privileged action.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPrivilege")
        public Boolean isPrivilege;

        /**
         * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-10T09:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        public static GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionDetails self = new GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionDetails setActionName(String actionName) {
            this.actionName = actionName;
            return this;
        }
        public String getActionName() {
            return this.actionName;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionDetails setIsPrivilege(Boolean isPrivilege) {
            this.isPrivilege = isPrivilege;
            return this;
        }
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionSummary extends TeaModel {
        /**
         * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The number of actions accessible to the RAM identity under the service.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionSummary self = new GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetails extends TeaModel {
        /**
         * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
         */
        @NameInMap("ActionDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionDetails> actionDetails;

        /**
         * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
         */
        @NameInMap("ActionSummary")
        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionSummary actionSummary;

        /**
         * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-15T12:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        /**
         * <p>The RAM code of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>ram</p>
         */
        @NameInMap("RAMCode")
        public String RAMCode;

        /**
         * <p>The list of associated cloud service codes.</p>
         */
        @NameInMap("ServiceCodes")
        public java.util.List<String> serviceCodes;

        public static GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetails self = new GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetails setActionDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionDetails> actionDetails) {
            this.actionDetails = actionDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetails setActionSummary(GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionSummary actionSummary) {
            this.actionSummary = actionSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetailsActionSummary getActionSummary() {
            return this.actionSummary;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetails setRAMCode(String RAMCode) {
            this.RAMCode = RAMCode;
            return this;
        }
        public String getRAMCode() {
            return this.RAMCode;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetails setServiceCodes(java.util.List<String> serviceCodes) {
            this.serviceCodes = serviceCodes;
            return this;
        }
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceSummary extends TeaModel {
        /**
         * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The number of cloud services accessible to the RAM identity.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceSummary self = new GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailInactiveRoleDetail extends TeaModel {
        /**
         * <p>The identity details.</p>
         */
        @NameInMap("IdentityDetail")
        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailIdentityDetail identityDetail;

        /**
         * <p>The list of details about the services accessible to the RAM identity.</p>
         */
        @NameInMap("ServiceDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetails> serviceDetails;

        /**
         * <p>The number of services accessible to and accessed by the RAM identity.</p>
         */
        @NameInMap("ServiceSummary")
        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceSummary serviceSummary;

        public static GetFindingResponseBodyFindingFindingDetailInactiveRoleDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailInactiveRoleDetail self = new GetFindingResponseBodyFindingFindingDetailInactiveRoleDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetail setIdentityDetail(GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailIdentityDetail identityDetail) {
            this.identityDetail = identityDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailIdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetail setServiceDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetails> serviceDetails) {
            this.serviceDetails = serviceDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetail setServiceSummary(GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceSummary serviceSummary) {
            this.serviceSummary = serviceSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetailServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailInactiveUserDetailIdentityDetail extends TeaModel {
        /**
         * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-06-01T10:00:00Z</p>
         */
        @NameInMap("CreatedTime")
        public String createdTime;

        /**
         * <p>The unique ID of the identity.</p>
         * 
         * <strong>example:</strong>
         * <p>28877424550****</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-20T15:30:00Z</p>
         */
        @NameInMap("LastActiveTime")
        public String lastActiveTime;

        public static GetFindingResponseBodyFindingFindingDetailInactiveUserDetailIdentityDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailInactiveUserDetailIdentityDetail self = new GetFindingResponseBodyFindingFindingDetailInactiveUserDetailIdentityDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailIdentityDetail setCreatedTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public String getCreatedTime() {
            return this.createdTime;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailIdentityDetail setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailIdentityDetail setLastActiveTime(String lastActiveTime) {
            this.lastActiveTime = lastActiveTime;
            return this;
        }
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionDetails extends TeaModel {
        /**
         * <p>The action information of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>oss:GetObject</p>
         */
        @NameInMap("ActionName")
        public String actionName;

        /**
         * <p>Indicates whether the action is a privileged action.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPrivilege")
        public Boolean isPrivilege;

        /**
         * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-10T09:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        public static GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionDetails self = new GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionDetails setActionName(String actionName) {
            this.actionName = actionName;
            return this;
        }
        public String getActionName() {
            return this.actionName;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionDetails setIsPrivilege(Boolean isPrivilege) {
            this.isPrivilege = isPrivilege;
            return this;
        }
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionSummary extends TeaModel {
        /**
         * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The number of actions accessible to the RAM identity under the service.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionSummary self = new GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetails extends TeaModel {
        /**
         * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
         */
        @NameInMap("ActionDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionDetails> actionDetails;

        /**
         * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
         */
        @NameInMap("ActionSummary")
        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionSummary actionSummary;

        /**
         * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-15T12:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        /**
         * <p>The RAM code of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>ram</p>
         */
        @NameInMap("RAMCode")
        public String RAMCode;

        /**
         * <p>The list of associated cloud service codes.</p>
         */
        @NameInMap("ServiceCodes")
        public java.util.List<String> serviceCodes;

        public static GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetails self = new GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetails setActionDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionDetails> actionDetails) {
            this.actionDetails = actionDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetails setActionSummary(GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionSummary actionSummary) {
            this.actionSummary = actionSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetailsActionSummary getActionSummary() {
            return this.actionSummary;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetails setRAMCode(String RAMCode) {
            this.RAMCode = RAMCode;
            return this;
        }
        public String getRAMCode() {
            return this.RAMCode;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetails setServiceCodes(java.util.List<String> serviceCodes) {
            this.serviceCodes = serviceCodes;
            return this;
        }
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceSummary extends TeaModel {
        /**
         * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The number of cloud services accessible to the RAM identity.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceSummary self = new GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailInactiveUserDetail extends TeaModel {
        /**
         * <p>The identity details.</p>
         */
        @NameInMap("IdentityDetail")
        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailIdentityDetail identityDetail;

        /**
         * <p>The list of details about the services accessible to the RAM identity.</p>
         */
        @NameInMap("ServiceDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetails> serviceDetails;

        /**
         * <p>The number of services accessible to and accessed by the RAM identity.</p>
         */
        @NameInMap("ServiceSummary")
        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceSummary serviceSummary;

        public static GetFindingResponseBodyFindingFindingDetailInactiveUserDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailInactiveUserDetail self = new GetFindingResponseBodyFindingFindingDetailInactiveUserDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetail setIdentityDetail(GetFindingResponseBodyFindingFindingDetailInactiveUserDetailIdentityDetail identityDetail) {
            this.identityDetail = identityDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailIdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetail setServiceDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetails> serviceDetails) {
            this.serviceDetails = serviceDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetail setServiceSummary(GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceSummary serviceSummary) {
            this.serviceSummary = serviceSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetailServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailIdentityDetail extends TeaModel {
        /**
         * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-06-01T10:00:00Z</p>
         */
        @NameInMap("CreatedTime")
        public String createdTime;

        /**
         * <p>The unique ID of the identity.</p>
         * 
         * <strong>example:</strong>
         * <p>28877424550****</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-20T15:30:00Z</p>
         */
        @NameInMap("LastActiveTime")
        public String lastActiveTime;

        public static GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailIdentityDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailIdentityDetail self = new GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailIdentityDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailIdentityDetail setCreatedTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public String getCreatedTime() {
            return this.createdTime;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailIdentityDetail setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailIdentityDetail setLastActiveTime(String lastActiveTime) {
            this.lastActiveTime = lastActiveTime;
            return this;
        }
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionDetails extends TeaModel {
        /**
         * <p>The action information of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>oss:GetObject</p>
         */
        @NameInMap("ActionName")
        public String actionName;

        /**
         * <p>Indicates whether the action is a privileged action.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPrivilege")
        public Boolean isPrivilege;

        /**
         * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-10T09:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        public static GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionDetails self = new GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionDetails setActionName(String actionName) {
            this.actionName = actionName;
            return this;
        }
        public String getActionName() {
            return this.actionName;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionDetails setIsPrivilege(Boolean isPrivilege) {
            this.isPrivilege = isPrivilege;
            return this;
        }
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionSummary extends TeaModel {
        /**
         * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The number of actions accessible to the RAM identity under the service.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionSummary self = new GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetails extends TeaModel {
        /**
         * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
         */
        @NameInMap("ActionDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionDetails> actionDetails;

        /**
         * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
         */
        @NameInMap("ActionSummary")
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionSummary actionSummary;

        /**
         * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-15T12:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        /**
         * <p>The RAM code of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>ram</p>
         */
        @NameInMap("RAMCode")
        public String RAMCode;

        /**
         * <p>The list of associated cloud service codes.</p>
         */
        @NameInMap("ServiceCodes")
        public java.util.List<String> serviceCodes;

        public static GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetails self = new GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetails setActionDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionDetails> actionDetails) {
            this.actionDetails = actionDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetails setActionSummary(GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionSummary actionSummary) {
            this.actionSummary = actionSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetailsActionSummary getActionSummary() {
            return this.actionSummary;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetails setRAMCode(String RAMCode) {
            this.RAMCode = RAMCode;
            return this;
        }
        public String getRAMCode() {
            return this.RAMCode;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetails setServiceCodes(java.util.List<String> serviceCodes) {
            this.serviceCodes = serviceCodes;
            return this;
        }
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceSummary extends TeaModel {
        /**
         * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The number of cloud services accessible to the RAM identity.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceSummary self = new GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetail extends TeaModel {
        /**
         * <p>The identity details.</p>
         */
        @NameInMap("IdentityDetail")
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailIdentityDetail identityDetail;

        /**
         * <p>The list of details about the services accessible to the RAM identity.</p>
         */
        @NameInMap("ServiceDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetails> serviceDetails;

        /**
         * <p>The number of services accessible to and accessed by the RAM identity.</p>
         */
        @NameInMap("ServiceSummary")
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceSummary serviceSummary;

        public static GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetail self = new GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetail setIdentityDetail(GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailIdentityDetail identityDetail) {
            this.identityDetail = identityDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailIdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetail setServiceDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetails> serviceDetails) {
            this.serviceDetails = serviceDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetail setServiceSummary(GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceSummary serviceSummary) {
            this.serviceSummary = serviceSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetailServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailIdentityDetail extends TeaModel {
        /**
         * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-06-01T10:00:00Z</p>
         */
        @NameInMap("CreatedTime")
        public String createdTime;

        /**
         * <p>The unique ID of the identity.</p>
         * 
         * <strong>example:</strong>
         * <p>28877424550****</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-20T15:30:00Z</p>
         */
        @NameInMap("LastActiveTime")
        public String lastActiveTime;

        public static GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailIdentityDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailIdentityDetail self = new GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailIdentityDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailIdentityDetail setCreatedTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public String getCreatedTime() {
            return this.createdTime;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailIdentityDetail setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailIdentityDetail setLastActiveTime(String lastActiveTime) {
            this.lastActiveTime = lastActiveTime;
            return this;
        }
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionDetails extends TeaModel {
        /**
         * <p>The action information of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>oss:GetObject</p>
         */
        @NameInMap("ActionName")
        public String actionName;

        /**
         * <p>Indicates whether the action is a privileged action.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPrivilege")
        public Boolean isPrivilege;

        /**
         * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-10T09:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        public static GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionDetails self = new GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionDetails setActionName(String actionName) {
            this.actionName = actionName;
            return this;
        }
        public String getActionName() {
            return this.actionName;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionDetails setIsPrivilege(Boolean isPrivilege) {
            this.isPrivilege = isPrivilege;
            return this;
        }
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionSummary extends TeaModel {
        /**
         * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The operations that the RAM identity can access under this service.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionSummary self = new GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetails extends TeaModel {
        /**
         * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
         */
        @NameInMap("ActionDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionDetails> actionDetails;

        /**
         * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
         */
        @NameInMap("ActionSummary")
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionSummary actionSummary;

        /**
         * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-15T12:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        /**
         * <p>The RAM code of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>ram</p>
         */
        @NameInMap("RAMCode")
        public String RAMCode;

        /**
         * <p>The list of associated cloud service codes.</p>
         */
        @NameInMap("ServiceCodes")
        public java.util.List<String> serviceCodes;

        public static GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetails self = new GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetails setActionDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionDetails> actionDetails) {
            this.actionDetails = actionDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetails setActionSummary(GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionSummary actionSummary) {
            this.actionSummary = actionSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetailsActionSummary getActionSummary() {
            return this.actionSummary;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetails setRAMCode(String RAMCode) {
            this.RAMCode = RAMCode;
            return this;
        }
        public String getRAMCode() {
            return this.RAMCode;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetails setServiceCodes(java.util.List<String> serviceCodes) {
            this.serviceCodes = serviceCodes;
            return this;
        }
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceSummary extends TeaModel {
        /**
         * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The number of cloud services accessible to the RAM identity.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceSummary self = new GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetail extends TeaModel {
        /**
         * <p>The identity details.</p>
         */
        @NameInMap("IdentityDetail")
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailIdentityDetail identityDetail;

        /**
         * <p>The list of details about the services accessible to the RAM identity.</p>
         */
        @NameInMap("ServiceDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetails> serviceDetails;

        /**
         * <p>The number of services accessible to and accessed by the RAM identity.</p>
         */
        @NameInMap("ServiceSummary")
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceSummary serviceSummary;

        public static GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetail self = new GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetail setIdentityDetail(GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailIdentityDetail identityDetail) {
            this.identityDetail = identityDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailIdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetail setServiceDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetails> serviceDetails) {
            this.serviceDetails = serviceDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetail setServiceSummary(GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceSummary serviceSummary) {
            this.serviceSummary = serviceSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetailServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailIdentityDetail extends TeaModel {
        /**
         * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-06-01T10:00:00Z</p>
         */
        @NameInMap("CreatedTime")
        public String createdTime;

        /**
         * <p>The unique ID of the identity.</p>
         * 
         * <strong>example:</strong>
         * <p>28877424550****</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-20T15:30:00Z</p>
         */
        @NameInMap("LastActiveTime")
        public String lastActiveTime;

        public static GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailIdentityDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailIdentityDetail self = new GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailIdentityDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailIdentityDetail setCreatedTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public String getCreatedTime() {
            return this.createdTime;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailIdentityDetail setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailIdentityDetail setLastActiveTime(String lastActiveTime) {
            this.lastActiveTime = lastActiveTime;
            return this;
        }
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionDetails extends TeaModel {
        /**
         * <p>The action information of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>oss:GetObject</p>
         */
        @NameInMap("ActionName")
        public String actionName;

        /**
         * <p>Indicates whether the action is a privileged action.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPrivilege")
        public Boolean isPrivilege;

        /**
         * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-10T09:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        public static GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionDetails self = new GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionDetails setActionName(String actionName) {
            this.actionName = actionName;
            return this;
        }
        public String getActionName() {
            return this.actionName;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionDetails setIsPrivilege(Boolean isPrivilege) {
            this.isPrivilege = isPrivilege;
            return this;
        }
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionSummary extends TeaModel {
        /**
         * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The operations that the RAM identity can access under this service.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionSummary self = new GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetails extends TeaModel {
        /**
         * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
         */
        @NameInMap("ActionDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionDetails> actionDetails;

        /**
         * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
         */
        @NameInMap("ActionSummary")
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionSummary actionSummary;

        /**
         * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-15T12:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        /**
         * <p>The RAM code of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>ram</p>
         */
        @NameInMap("RAMCode")
        public String RAMCode;

        /**
         * <p>The list of associated cloud service codes.</p>
         */
        @NameInMap("ServiceCodes")
        public java.util.List<String> serviceCodes;

        public static GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetails self = new GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetails setActionDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionDetails> actionDetails) {
            this.actionDetails = actionDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetails setActionSummary(GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionSummary actionSummary) {
            this.actionSummary = actionSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetailsActionSummary getActionSummary() {
            return this.actionSummary;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetails setRAMCode(String RAMCode) {
            this.RAMCode = RAMCode;
            return this;
        }
        public String getRAMCode() {
            return this.RAMCode;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetails setServiceCodes(java.util.List<String> serviceCodes) {
            this.serviceCodes = serviceCodes;
            return this;
        }
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceSummary extends TeaModel {
        /**
         * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The number of cloud services accessible to the RAM identity.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceSummary self = new GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetail extends TeaModel {
        /**
         * <p>The identity details.</p>
         */
        @NameInMap("IdentityDetail")
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailIdentityDetail identityDetail;

        /**
         * <p>The list of details about the services accessible to the RAM identity.</p>
         */
        @NameInMap("ServiceDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetails> serviceDetails;

        /**
         * <p>The number of services accessible to and accessed by the RAM identity.</p>
         */
        @NameInMap("ServiceSummary")
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceSummary serviceSummary;

        public static GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetail self = new GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetail setIdentityDetail(GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailIdentityDetail identityDetail) {
            this.identityDetail = identityDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailIdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetail setServiceDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetails> serviceDetails) {
            this.serviceDetails = serviceDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetail setServiceSummary(GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceSummary serviceSummary) {
            this.serviceSummary = serviceSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetailServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailIdentityDetail extends TeaModel {
        /**
         * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-06-01T10:00:00Z</p>
         */
        @NameInMap("CreatedTime")
        public String createdTime;

        /**
         * <p>The unique ID of the identity.</p>
         * 
         * <strong>example:</strong>
         * <p>28877424550****</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-20T15:30:00Z</p>
         */
        @NameInMap("LastActiveTime")
        public String lastActiveTime;

        public static GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailIdentityDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailIdentityDetail self = new GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailIdentityDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailIdentityDetail setCreatedTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public String getCreatedTime() {
            return this.createdTime;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailIdentityDetail setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailIdentityDetail setLastActiveTime(String lastActiveTime) {
            this.lastActiveTime = lastActiveTime;
            return this;
        }
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionDetails extends TeaModel {
        /**
         * <p>The action information of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>oss:GetObject</p>
         */
        @NameInMap("ActionName")
        public String actionName;

        /**
         * <p>Indicates whether the action is a privileged action.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPrivilege")
        public Boolean isPrivilege;

        /**
         * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-10T09:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        public static GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionDetails self = new GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionDetails setActionName(String actionName) {
            this.actionName = actionName;
            return this;
        }
        public String getActionName() {
            return this.actionName;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionDetails setIsPrivilege(Boolean isPrivilege) {
            this.isPrivilege = isPrivilege;
            return this;
        }
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionSummary extends TeaModel {
        /**
         * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The operations that the RAM identity can access under this service.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionSummary self = new GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetails extends TeaModel {
        /**
         * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
         */
        @NameInMap("ActionDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionDetails> actionDetails;

        /**
         * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
         */
        @NameInMap("ActionSummary")
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionSummary actionSummary;

        /**
         * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-15T12:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        /**
         * <p>The RAM code of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>ram</p>
         */
        @NameInMap("RAMCode")
        public String RAMCode;

        /**
         * <p>The list of associated cloud service codes.</p>
         */
        @NameInMap("ServiceCodes")
        public java.util.List<String> serviceCodes;

        public static GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetails self = new GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetails setActionDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionDetails> actionDetails) {
            this.actionDetails = actionDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetails setActionSummary(GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionSummary actionSummary) {
            this.actionSummary = actionSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetailsActionSummary getActionSummary() {
            return this.actionSummary;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetails setRAMCode(String RAMCode) {
            this.RAMCode = RAMCode;
            return this;
        }
        public String getRAMCode() {
            return this.RAMCode;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetails setServiceCodes(java.util.List<String> serviceCodes) {
            this.serviceCodes = serviceCodes;
            return this;
        }
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceSummary extends TeaModel {
        /**
         * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The number of cloud services accessible to the RAM identity.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceSummary self = new GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetail extends TeaModel {
        /**
         * <p>The identity details.</p>
         */
        @NameInMap("IdentityDetail")
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailIdentityDetail identityDetail;

        /**
         * <p>The list of details about the services accessible to the RAM identity.</p>
         */
        @NameInMap("ServiceDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetails> serviceDetails;

        /**
         * <p>The number of services accessible to and accessed by the RAM identity.</p>
         */
        @NameInMap("ServiceSummary")
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceSummary serviceSummary;

        public static GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetail self = new GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetail setIdentityDetail(GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailIdentityDetail identityDetail) {
            this.identityDetail = identityDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailIdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetail setServiceDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetails> serviceDetails) {
            this.serviceDetails = serviceDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetail setServiceSummary(GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceSummary serviceSummary) {
            this.serviceSummary = serviceSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetailServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailSuperRoleDetailIdentityDetail extends TeaModel {
        /**
         * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-06-01T10:00:00Z</p>
         */
        @NameInMap("CreatedTime")
        public String createdTime;

        /**
         * <p>The unique ID of the identity.</p>
         * 
         * <strong>example:</strong>
         * <p>28877424550****</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-20T15:30:00Z</p>
         */
        @NameInMap("LastActiveTime")
        public String lastActiveTime;

        public static GetFindingResponseBodyFindingFindingDetailSuperRoleDetailIdentityDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailSuperRoleDetailIdentityDetail self = new GetFindingResponseBodyFindingFindingDetailSuperRoleDetailIdentityDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailIdentityDetail setCreatedTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public String getCreatedTime() {
            return this.createdTime;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailIdentityDetail setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailIdentityDetail setLastActiveTime(String lastActiveTime) {
            this.lastActiveTime = lastActiveTime;
            return this;
        }
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionDetails extends TeaModel {
        /**
         * <p>The action information of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>oss:GetObject</p>
         */
        @NameInMap("ActionName")
        public String actionName;

        /**
         * <p>Indicates whether the action is a privileged action.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPrivilege")
        public Boolean isPrivilege;

        /**
         * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-10T09:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        public static GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionDetails self = new GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionDetails setActionName(String actionName) {
            this.actionName = actionName;
            return this;
        }
        public String getActionName() {
            return this.actionName;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionDetails setIsPrivilege(Boolean isPrivilege) {
            this.isPrivilege = isPrivilege;
            return this;
        }
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionSummary extends TeaModel {
        /**
         * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The operations that the RAM identity can access under this service.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionSummary self = new GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetails extends TeaModel {
        /**
         * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
         */
        @NameInMap("ActionDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionDetails> actionDetails;

        /**
         * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
         */
        @NameInMap("ActionSummary")
        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionSummary actionSummary;

        /**
         * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-15T12:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        /**
         * <p>The RAM code of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>ram</p>
         */
        @NameInMap("RAMCode")
        public String RAMCode;

        /**
         * <p>The list of associated cloud service codes.</p>
         */
        @NameInMap("ServiceCodes")
        public java.util.List<String> serviceCodes;

        public static GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetails self = new GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetails setActionDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionDetails> actionDetails) {
            this.actionDetails = actionDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetails setActionSummary(GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionSummary actionSummary) {
            this.actionSummary = actionSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetailsActionSummary getActionSummary() {
            return this.actionSummary;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetails setRAMCode(String RAMCode) {
            this.RAMCode = RAMCode;
            return this;
        }
        public String getRAMCode() {
            return this.RAMCode;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetails setServiceCodes(java.util.List<String> serviceCodes) {
            this.serviceCodes = serviceCodes;
            return this;
        }
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceSummary extends TeaModel {
        /**
         * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The number of cloud services accessible to the RAM identity.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceSummary self = new GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailSuperRoleDetail extends TeaModel {
        /**
         * <p>The identity details.</p>
         */
        @NameInMap("IdentityDetail")
        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailIdentityDetail identityDetail;

        /**
         * <p>The list of details about the services accessible to the RAM identity.</p>
         */
        @NameInMap("ServiceDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetails> serviceDetails;

        /**
         * <p>The number of services accessible to and accessed by the RAM identity.</p>
         */
        @NameInMap("ServiceSummary")
        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceSummary serviceSummary;

        public static GetFindingResponseBodyFindingFindingDetailSuperRoleDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailSuperRoleDetail self = new GetFindingResponseBodyFindingFindingDetailSuperRoleDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetail setIdentityDetail(GetFindingResponseBodyFindingFindingDetailSuperRoleDetailIdentityDetail identityDetail) {
            this.identityDetail = identityDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailIdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetail setServiceDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetails> serviceDetails) {
            this.serviceDetails = serviceDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetail setServiceSummary(GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceSummary serviceSummary) {
            this.serviceSummary = serviceSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetailServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailSuperUserDetailIdentityDetail extends TeaModel {
        /**
         * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-06-01T10:00:00Z</p>
         */
        @NameInMap("CreatedTime")
        public String createdTime;

        /**
         * <p>The unique ID of the identity.</p>
         * 
         * <strong>example:</strong>
         * <p>28877424550******</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-20T15:30:00Z</p>
         */
        @NameInMap("LastActiveTime")
        public String lastActiveTime;

        public static GetFindingResponseBodyFindingFindingDetailSuperUserDetailIdentityDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailSuperUserDetailIdentityDetail self = new GetFindingResponseBodyFindingFindingDetailSuperUserDetailIdentityDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailIdentityDetail setCreatedTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public String getCreatedTime() {
            return this.createdTime;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailIdentityDetail setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailIdentityDetail setLastActiveTime(String lastActiveTime) {
            this.lastActiveTime = lastActiveTime;
            return this;
        }
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionDetails extends TeaModel {
        /**
         * <p>The action information of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>oss:GetObject</p>
         */
        @NameInMap("ActionName")
        public String actionName;

        /**
         * <p>Indicates whether the action is a privileged action.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPrivilege")
        public Boolean isPrivilege;

        /**
         * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-10T09:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        public static GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionDetails self = new GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionDetails setActionName(String actionName) {
            this.actionName = actionName;
            return this;
        }
        public String getActionName() {
            return this.actionName;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionDetails setIsPrivilege(Boolean isPrivilege) {
            this.isPrivilege = isPrivilege;
            return this;
        }
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionSummary extends TeaModel {
        /**
         * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The operations that the RAM identity can access under this service.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionSummary self = new GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetails extends TeaModel {
        /**
         * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
         */
        @NameInMap("ActionDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionDetails> actionDetails;

        /**
         * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
         */
        @NameInMap("ActionSummary")
        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionSummary actionSummary;

        /**
         * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-15T12:00:00Z</p>
         */
        @NameInMap("LastAccessedTime")
        public String lastAccessedTime;

        /**
         * <p>The RAM code of the cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>ram</p>
         */
        @NameInMap("RAMCode")
        public String RAMCode;

        /**
         * <p>The list of associated cloud service codes.</p>
         */
        @NameInMap("ServiceCodes")
        public java.util.List<String> serviceCodes;

        public static GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetails build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetails self = new GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetails();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetails setActionDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionDetails> actionDetails) {
            this.actionDetails = actionDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetails setActionSummary(GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionSummary actionSummary) {
            this.actionSummary = actionSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetailsActionSummary getActionSummary() {
            return this.actionSummary;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetails setLastAccessedTime(String lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
            return this;
        }
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetails setRAMCode(String RAMCode) {
            this.RAMCode = RAMCode;
            return this;
        }
        public String getRAMCode() {
            return this.RAMCode;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetails setServiceCodes(java.util.List<String> serviceCodes) {
            this.serviceCodes = serviceCodes;
            return this;
        }
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceSummary extends TeaModel {
        /**
         * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Accessed")
        public Integer accessed;

        /**
         * <p>The number of cloud services accessible to the RAM identity.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Granted")
        public Integer granted;

        public static GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceSummary build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceSummary self = new GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceSummary();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceSummary setAccessed(Integer accessed) {
            this.accessed = accessed;
            return this;
        }
        public Integer getAccessed() {
            return this.accessed;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceSummary setGranted(Integer granted) {
            this.granted = granted;
            return this;
        }
        public Integer getGranted() {
            return this.granted;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetailSuperUserDetail extends TeaModel {
        /**
         * <p>The identity details.</p>
         */
        @NameInMap("IdentityDetail")
        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailIdentityDetail identityDetail;

        /**
         * <p>The list of details about the services accessible to the RAM identity.</p>
         */
        @NameInMap("ServiceDetails")
        public java.util.List<GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetails> serviceDetails;

        /**
         * <p>The number of services accessible to and accessed by the RAM identity.</p>
         */
        @NameInMap("ServiceSummary")
        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceSummary serviceSummary;

        public static GetFindingResponseBodyFindingFindingDetailSuperUserDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetailSuperUserDetail self = new GetFindingResponseBodyFindingFindingDetailSuperUserDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetail setIdentityDetail(GetFindingResponseBodyFindingFindingDetailSuperUserDetailIdentityDetail identityDetail) {
            this.identityDetail = identityDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailIdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetail setServiceDetails(java.util.List<GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetails> serviceDetails) {
            this.serviceDetails = serviceDetails;
            return this;
        }
        public java.util.List<GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        public GetFindingResponseBodyFindingFindingDetailSuperUserDetail setServiceSummary(GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceSummary serviceSummary) {
            this.serviceSummary = serviceSummary;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailSuperUserDetailServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

    }

    public static class GetFindingResponseBodyFindingFindingDetail extends TeaModel {
        /**
         * <p>The details of the external access analysis type.</p>
         */
        @NameInMap("ExternalAccessDetail")
        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetail externalAccessDetail;

        /**
         * <p>The details of the inactive role type.</p>
         */
        @NameInMap("InactiveRoleDetail")
        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetail inactiveRoleDetail;

        /**
         * <p>The details of the inactive user type.</p>
         */
        @NameInMap("InactiveUserDetail")
        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetail inactiveUserDetail;

        /**
         * <p>The details of the over-privileged role type.</p>
         */
        @NameInMap("OverPrivilegedRoleDetail")
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetail overPrivilegedRoleDetail;

        /**
         * <p>The details of the over-authorization user type.</p>
         */
        @NameInMap("OverPrivilegedUserDetail")
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetail overPrivilegedUserDetail;

        /**
         * <p>The details of the privilege escalation role type.</p>
         */
        @NameInMap("PrivilegeEscalationRoleDetail")
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetail privilegeEscalationRoleDetail;

        /**
         * <p>The details of the privilege escalation user type.</p>
         */
        @NameInMap("PrivilegeEscalationUserDetail")
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetail privilegeEscalationUserDetail;

        /**
         * <p>The details of the super administrator role type.</p>
         */
        @NameInMap("SuperRoleDetail")
        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetail superRoleDetail;

        /**
         * <p>The details of the super administrator user type.</p>
         */
        @NameInMap("SuperUserDetail")
        public GetFindingResponseBodyFindingFindingDetailSuperUserDetail superUserDetail;

        public static GetFindingResponseBodyFindingFindingDetail build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFindingFindingDetail self = new GetFindingResponseBodyFindingFindingDetail();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFindingFindingDetail setExternalAccessDetail(GetFindingResponseBodyFindingFindingDetailExternalAccessDetail externalAccessDetail) {
            this.externalAccessDetail = externalAccessDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailExternalAccessDetail getExternalAccessDetail() {
            return this.externalAccessDetail;
        }

        public GetFindingResponseBodyFindingFindingDetail setInactiveRoleDetail(GetFindingResponseBodyFindingFindingDetailInactiveRoleDetail inactiveRoleDetail) {
            this.inactiveRoleDetail = inactiveRoleDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailInactiveRoleDetail getInactiveRoleDetail() {
            return this.inactiveRoleDetail;
        }

        public GetFindingResponseBodyFindingFindingDetail setInactiveUserDetail(GetFindingResponseBodyFindingFindingDetailInactiveUserDetail inactiveUserDetail) {
            this.inactiveUserDetail = inactiveUserDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailInactiveUserDetail getInactiveUserDetail() {
            return this.inactiveUserDetail;
        }

        public GetFindingResponseBodyFindingFindingDetail setOverPrivilegedRoleDetail(GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetail overPrivilegedRoleDetail) {
            this.overPrivilegedRoleDetail = overPrivilegedRoleDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedRoleDetail getOverPrivilegedRoleDetail() {
            return this.overPrivilegedRoleDetail;
        }

        public GetFindingResponseBodyFindingFindingDetail setOverPrivilegedUserDetail(GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetail overPrivilegedUserDetail) {
            this.overPrivilegedUserDetail = overPrivilegedUserDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailOverPrivilegedUserDetail getOverPrivilegedUserDetail() {
            return this.overPrivilegedUserDetail;
        }

        public GetFindingResponseBodyFindingFindingDetail setPrivilegeEscalationRoleDetail(GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetail privilegeEscalationRoleDetail) {
            this.privilegeEscalationRoleDetail = privilegeEscalationRoleDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationRoleDetail getPrivilegeEscalationRoleDetail() {
            return this.privilegeEscalationRoleDetail;
        }

        public GetFindingResponseBodyFindingFindingDetail setPrivilegeEscalationUserDetail(GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetail privilegeEscalationUserDetail) {
            this.privilegeEscalationUserDetail = privilegeEscalationUserDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailPrivilegeEscalationUserDetail getPrivilegeEscalationUserDetail() {
            return this.privilegeEscalationUserDetail;
        }

        public GetFindingResponseBodyFindingFindingDetail setSuperRoleDetail(GetFindingResponseBodyFindingFindingDetailSuperRoleDetail superRoleDetail) {
            this.superRoleDetail = superRoleDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailSuperRoleDetail getSuperRoleDetail() {
            return this.superRoleDetail;
        }

        public GetFindingResponseBodyFindingFindingDetail setSuperUserDetail(GetFindingResponseBodyFindingFindingDetailSuperUserDetail superUserDetail) {
            this.superUserDetail = superUserDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetailSuperUserDetail getSuperUserDetail() {
            return this.superUserDetail;
        }

    }

    public static class GetFindingResponseBodyFinding extends TeaModel {
        /**
         * <p>The time when the resource was last analyzed. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-18T10:35:36Z</p>
         */
        @NameInMap("AnalyzedTime")
        public String analyzedTime;

        /**
         * <p>The time when the finding for the resource was created. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-18T10:35:36Z</p>
         */
        @NameInMap("CreatedTime")
        public String createdTime;

        /**
         * <p>The error message during the analysis process. The value is null if no error occurs.</p>
         * 
         * <strong>example:</strong>
         * <p>ACCESS_DENIED</p>
         */
        @NameInMap("Error")
        public String error;

        /**
         * <p>The finding details.</p>
         */
        @NameInMap("FindingDetail")
        public GetFindingResponseBodyFindingFindingDetail findingDetail;

        /**
         * <p>The type of the finding.</p>
         * 
         * <strong>example:</strong>
         * <p>PrivilegeEscalationUser</p>
         */
        @NameInMap("FindingType")
        public String findingType;

        /**
         * <p>Finding Id</p>
         * 
         * <strong>example:</strong>
         * <p>da167948-446e-4df8-b8cb-159a3930f148</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The ARN of the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123:user/user-example</p>
         */
        @NameInMap("ResourceArn")
        public String resourceArn;

        /**
         * <p>The ID of the account that owns the resource analyzed by the finding.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123</p>
         */
        @NameInMap("ResourceOwnerAccount")
        public String resourceOwnerAccount;

        /**
         * <p>The type of the resource, formatted as the unified identifier definition for Alibaba Cloud resources.</p>
         * 
         * <strong>example:</strong>
         * <p>ACS::RAM::User</p>
         */
        @NameInMap("ResourceType")
        public String resourceType;

        /**
         * <p>The status of the finding.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The time when the finding for the resource was updated. The time is in ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-19T02:25:51Z</p>
         */
        @NameInMap("UpdatedTime")
        public String updatedTime;

        public static GetFindingResponseBodyFinding build(java.util.Map<String, ?> map) throws Exception {
            GetFindingResponseBodyFinding self = new GetFindingResponseBodyFinding();
            return TeaModel.build(map, self);
        }

        public GetFindingResponseBodyFinding setAnalyzedTime(String analyzedTime) {
            this.analyzedTime = analyzedTime;
            return this;
        }
        public String getAnalyzedTime() {
            return this.analyzedTime;
        }

        public GetFindingResponseBodyFinding setCreatedTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public String getCreatedTime() {
            return this.createdTime;
        }

        public GetFindingResponseBodyFinding setError(String error) {
            this.error = error;
            return this;
        }
        public String getError() {
            return this.error;
        }

        public GetFindingResponseBodyFinding setFindingDetail(GetFindingResponseBodyFindingFindingDetail findingDetail) {
            this.findingDetail = findingDetail;
            return this;
        }
        public GetFindingResponseBodyFindingFindingDetail getFindingDetail() {
            return this.findingDetail;
        }

        public GetFindingResponseBodyFinding setFindingType(String findingType) {
            this.findingType = findingType;
            return this;
        }
        public String getFindingType() {
            return this.findingType;
        }

        public GetFindingResponseBodyFinding setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetFindingResponseBodyFinding setResourceArn(String resourceArn) {
            this.resourceArn = resourceArn;
            return this;
        }
        public String getResourceArn() {
            return this.resourceArn;
        }

        public GetFindingResponseBodyFinding setResourceOwnerAccount(String resourceOwnerAccount) {
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }
        public String getResourceOwnerAccount() {
            return this.resourceOwnerAccount;
        }

        public GetFindingResponseBodyFinding setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public GetFindingResponseBodyFinding setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetFindingResponseBodyFinding setUpdatedTime(String updatedTime) {
            this.updatedTime = updatedTime;
            return this;
        }
        public String getUpdatedTime() {
            return this.updatedTime;
        }

    }

}
