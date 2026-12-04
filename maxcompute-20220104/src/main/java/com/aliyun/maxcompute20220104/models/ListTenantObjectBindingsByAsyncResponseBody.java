// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListTenantObjectBindingsByAsyncResponseBody extends TeaModel {
    /**
     * <p>The binding query results and pagination information.</p>
     */
    @NameInMap("data")
    public ListTenantObjectBindingsByAsyncResponseBodyData data;

    /**
     * <p>The error code returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidParameter</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The request ID, which can be used to locate server-side call logs.</p>
     * 
     * <strong>example:</strong>
     * <p>EFAB5AA9-394A-5B28-81FB-A32F03C4DD13</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListTenantObjectBindingsByAsyncResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTenantObjectBindingsByAsyncResponseBody self = new ListTenantObjectBindingsByAsyncResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTenantObjectBindingsByAsyncResponseBody setData(ListTenantObjectBindingsByAsyncResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListTenantObjectBindingsByAsyncResponseBodyData getData() {
        return this.data;
    }

    public ListTenantObjectBindingsByAsyncResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListTenantObjectBindingsByAsyncResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListTenantObjectBindingsByAsyncResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListTenantObjectBindingsByAsyncResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityPropertiesProjectProtection extends TeaModel {
        /**
         * <p>The exception policy for project protection, represented as a JSON string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Version&quot;:&quot;1&quot;,&quot;Statement&quot;:[]}</p>
         */
        @NameInMap("exceptionPolicy")
        public String exceptionPolicy;

        /**
         * <p>Indicates whether project protection is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("protected")
        public Boolean _protected;

        public static ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityPropertiesProjectProtection build(java.util.Map<String, ?> map) throws Exception {
            ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityPropertiesProjectProtection self = new ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityPropertiesProjectProtection();
            return TeaModel.build(map, self);
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityPropertiesProjectProtection setExceptionPolicy(String exceptionPolicy) {
            this.exceptionPolicy = exceptionPolicy;
            return this;
        }
        public String getExceptionPolicy() {
            return this.exceptionPolicy;
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityPropertiesProjectProtection set_protected(Boolean _protected) {
            this._protected = _protected;
            return this;
        }
        public Boolean get_protected() {
            return this._protected;
        }

    }

    public static class ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties extends TeaModel {
        /**
         * <p>Indicates whether download permission control is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableDownloadPrivilege")
        public Boolean enableDownloadPrivilege;

        /**
         * <p>Indicates whether RAM resource-level access control is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableRAMResourceAccessControl")
        public Boolean enableRAMResourceAccessControl;

        /**
         * <p>Indicates whether tenant resource access control is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableTenantResourceAccessControl")
        public Boolean enableTenantResourceAccessControl;

        /**
         * <p>Indicates whether label-based access control is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("labelSecurity")
        public Boolean labelSecurity;

        /**
         * <p>Indicates whether the object creator has access permissions for the objects they create.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("objectCreatorHasAccessPermission")
        public Boolean objectCreatorHasAccessPermission;

        /**
         * <p>Indicates whether the object creator has grant permissions for the objects they create.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("objectCreatorHasGrantPermission")
        public Boolean objectCreatorHasGrantPermission;

        /**
         * <p>The project protection configurations and exception policies.</p>
         */
        @NameInMap("projectProtection")
        public ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityPropertiesProjectProtection projectProtection;

        /**
         * <p>Indicates whether ACL authorization is enabled. A value of true indicates that it is enabled, and a value of false indicates that it is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("usingAcl")
        public Boolean usingAcl;

        /**
         * <p>Indicates whether policy authorization is enabled. A value of true indicates that it is enabled, and a value of false indicates that it is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("usingPolicy")
        public Boolean usingPolicy;

        public static ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties build(java.util.Map<String, ?> map) throws Exception {
            ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties self = new ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties();
            return TeaModel.build(map, self);
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties setEnableDownloadPrivilege(Boolean enableDownloadPrivilege) {
            this.enableDownloadPrivilege = enableDownloadPrivilege;
            return this;
        }
        public Boolean getEnableDownloadPrivilege() {
            return this.enableDownloadPrivilege;
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties setEnableRAMResourceAccessControl(Boolean enableRAMResourceAccessControl) {
            this.enableRAMResourceAccessControl = enableRAMResourceAccessControl;
            return this;
        }
        public Boolean getEnableRAMResourceAccessControl() {
            return this.enableRAMResourceAccessControl;
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties setEnableTenantResourceAccessControl(Boolean enableTenantResourceAccessControl) {
            this.enableTenantResourceAccessControl = enableTenantResourceAccessControl;
            return this;
        }
        public Boolean getEnableTenantResourceAccessControl() {
            return this.enableTenantResourceAccessControl;
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties setLabelSecurity(Boolean labelSecurity) {
            this.labelSecurity = labelSecurity;
            return this;
        }
        public Boolean getLabelSecurity() {
            return this.labelSecurity;
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties setObjectCreatorHasAccessPermission(Boolean objectCreatorHasAccessPermission) {
            this.objectCreatorHasAccessPermission = objectCreatorHasAccessPermission;
            return this;
        }
        public Boolean getObjectCreatorHasAccessPermission() {
            return this.objectCreatorHasAccessPermission;
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties setObjectCreatorHasGrantPermission(Boolean objectCreatorHasGrantPermission) {
            this.objectCreatorHasGrantPermission = objectCreatorHasGrantPermission;
            return this;
        }
        public Boolean getObjectCreatorHasGrantPermission() {
            return this.objectCreatorHasGrantPermission;
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties setProjectProtection(ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityPropertiesProjectProtection projectProtection) {
            this.projectProtection = projectProtection;
            return this;
        }
        public ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityPropertiesProjectProtection getProjectProtection() {
            return this.projectProtection;
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties setUsingAcl(Boolean usingAcl) {
            this.usingAcl = usingAcl;
            return this;
        }
        public Boolean getUsingAcl() {
            return this.usingAcl;
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties setUsingPolicy(Boolean usingPolicy) {
            this.usingPolicy = usingPolicy;
            return this;
        }
        public Boolean getUsingPolicy() {
            return this.usingPolicy;
        }

    }

    public static class ListTenantObjectBindingsByAsyncResponseBodyDataValues extends TeaModel {
        /**
         * <p>The name of the tenant resource bound to the project.</p>
         * 
         * <strong>example:</strong>
         * <p>example_quota</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The name of the MaxCompute project bound to the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The security configurations of the bound project. This field may be returned when querying projects bound to a resource.</p>
         */
        @NameInMap("securityProperties")
        public ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties securityProperties;

        /**
         * <p>The current status of the bound project. A value of AVAILABLE indicates that the project is available.</p>
         * 
         * <strong>example:</strong>
         * <p>AVAILABLE</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The type of the returned object. The specific meaning depends on the query dimension. When projects are queried by resource, the project type is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>MANAGED</p>
         */
        @NameInMap("type")
        public String type;

        public static ListTenantObjectBindingsByAsyncResponseBodyDataValues build(java.util.Map<String, ?> map) throws Exception {
            ListTenantObjectBindingsByAsyncResponseBodyDataValues self = new ListTenantObjectBindingsByAsyncResponseBodyDataValues();
            return TeaModel.build(map, self);
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValues setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValues setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValues setSecurityProperties(ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties securityProperties) {
            this.securityProperties = securityProperties;
            return this;
        }
        public ListTenantObjectBindingsByAsyncResponseBodyDataValuesSecurityProperties getSecurityProperties() {
            return this.securityProperties;
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValues setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListTenantObjectBindingsByAsyncResponseBodyDataValues setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListTenantObjectBindingsByAsyncResponseBodyData extends TeaModel {
        /**
         * <p>The pagination cursor for the next page. This field is empty when no subsequent records exist.</p>
         * 
         * <strong>example:</strong>
         * <p>next-page-token</p>
         */
        @NameInMap("marker")
        public String marker;

        /**
         * <p>The actual number of bindings returned on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("maxItem")
        public Integer maxItem;

        /**
         * <p>The list of bindings on the current page.</p>
         */
        @NameInMap("values")
        public java.util.List<ListTenantObjectBindingsByAsyncResponseBodyDataValues> values;

        public static ListTenantObjectBindingsByAsyncResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListTenantObjectBindingsByAsyncResponseBodyData self = new ListTenantObjectBindingsByAsyncResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListTenantObjectBindingsByAsyncResponseBodyData setMarker(String marker) {
            this.marker = marker;
            return this;
        }
        public String getMarker() {
            return this.marker;
        }

        public ListTenantObjectBindingsByAsyncResponseBodyData setMaxItem(Integer maxItem) {
            this.maxItem = maxItem;
            return this;
        }
        public Integer getMaxItem() {
            return this.maxItem;
        }

        public ListTenantObjectBindingsByAsyncResponseBodyData setValues(java.util.List<ListTenantObjectBindingsByAsyncResponseBodyDataValues> values) {
            this.values = values;
            return this;
        }
        public java.util.List<ListTenantObjectBindingsByAsyncResponseBodyDataValues> getValues() {
            return this.values;
        }

    }

}
