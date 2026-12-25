// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListEnabledExtensionsForProjectResponseBody extends TeaModel {
    /**
     * <p>The list of extensions that take effect under the specified conditions. An empty array is returned if no matches are found.</p>
     */
    @NameInMap("Extensions")
    public java.util.List<ListEnabledExtensionsForProjectResponseBodyExtensions> extensions;

    /**
     * <p>The unique identifier of the request. Provide this value when troubleshooting issues.</p>
     * 
     * <strong>example:</strong>
     * <p>4BFA702A-9F6B-4ACF-81B5-0E6EF10EE825</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListEnabledExtensionsForProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListEnabledExtensionsForProjectResponseBody self = new ListEnabledExtensionsForProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public ListEnabledExtensionsForProjectResponseBody setExtensions(java.util.List<ListEnabledExtensionsForProjectResponseBodyExtensions> extensions) {
        this.extensions = extensions;
        return this;
    }
    public java.util.List<ListEnabledExtensionsForProjectResponseBodyExtensions> getExtensions() {
        return this.extensions;
    }

    public ListEnabledExtensionsForProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListEnabledExtensionsForProjectResponseBodyExtensions extends TeaModel {
        /**
         * <p>The ID of the user who created the extension.</p>
         * 
         * <strong>example:</strong>
         * <p>21323672****5500</p>
         */
        @NameInMap("CreateUser")
        public String createUser;

        /**
         * <p>The unique code of the extension. You can use this value to verify the query results after enabling or disabling the extension.</p>
         * 
         * <strong>example:</strong>
         * <p>a12bc3456789426e9f013ab456789def</p>
         */
        @NameInMap("ExtensionCode")
        public String extensionCode;

        /**
         * <p>The description of the extension.</p>
         * 
         * <strong>example:</strong>
         * <p>Checks whether the code complies with team specifications before submitting an SQL file</p>
         */
        @NameInMap("ExtensionDesc")
        public String extensionDesc;

        /**
         * <p>The name of the extension.</p>
         * 
         * <strong>example:</strong>
         * <p>SQL submission specification check</p>
         */
        @NameInMap("ExtensionName")
        public String extensionName;

        /**
         * <p>The ID of the user who last modified the extension. This field may not be returned if the modifier information is not provided.</p>
         * 
         * <strong>example:</strong>
         * <p>21323672****5501</p>
         */
        @NameInMap("ModifyUser")
        public String modifyUser;

        /**
         * <p>The user ID of the extension owner.</p>
         * 
         * <strong>example:</strong>
         * <p>21323672****5500</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The parameter settings of the extension. This field may be absent when querying extensions that apply to an event. To view the settings, call the GetExtension operation.</p>
         * 
         * <strong>example:</strong>
         * <p>extension.project.disabled=123458</p>
         */
        @NameInMap("ParameterSetting")
        public String parameterSetting;

        /**
         * <p>The ID of the tenant to which the extension belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789012345</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static ListEnabledExtensionsForProjectResponseBodyExtensions build(java.util.Map<String, ?> map) throws Exception {
            ListEnabledExtensionsForProjectResponseBodyExtensions self = new ListEnabledExtensionsForProjectResponseBodyExtensions();
            return TeaModel.build(map, self);
        }

        public ListEnabledExtensionsForProjectResponseBodyExtensions setCreateUser(String createUser) {
            this.createUser = createUser;
            return this;
        }
        public String getCreateUser() {
            return this.createUser;
        }

        public ListEnabledExtensionsForProjectResponseBodyExtensions setExtensionCode(String extensionCode) {
            this.extensionCode = extensionCode;
            return this;
        }
        public String getExtensionCode() {
            return this.extensionCode;
        }

        public ListEnabledExtensionsForProjectResponseBodyExtensions setExtensionDesc(String extensionDesc) {
            this.extensionDesc = extensionDesc;
            return this;
        }
        public String getExtensionDesc() {
            return this.extensionDesc;
        }

        public ListEnabledExtensionsForProjectResponseBodyExtensions setExtensionName(String extensionName) {
            this.extensionName = extensionName;
            return this;
        }
        public String getExtensionName() {
            return this.extensionName;
        }

        public ListEnabledExtensionsForProjectResponseBodyExtensions setModifyUser(String modifyUser) {
            this.modifyUser = modifyUser;
            return this;
        }
        public String getModifyUser() {
            return this.modifyUser;
        }

        public ListEnabledExtensionsForProjectResponseBodyExtensions setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListEnabledExtensionsForProjectResponseBodyExtensions setParameterSetting(String parameterSetting) {
            this.parameterSetting = parameterSetting;
            return this;
        }
        public String getParameterSetting() {
            return this.parameterSetting;
        }

        public ListEnabledExtensionsForProjectResponseBodyExtensions setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

}
