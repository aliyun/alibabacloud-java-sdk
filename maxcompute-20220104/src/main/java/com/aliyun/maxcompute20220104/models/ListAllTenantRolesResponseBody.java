// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAllTenantRolesResponseBody extends TeaModel {
    /**
     * <p>The list of tenant roles.</p>
     */
    @NameInMap("data")
    public ListAllTenantRolesResponseBodyData data;

    /**
     * <p>The unique ID of the API request. You can provide this ID to troubleshoot API call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListAllTenantRolesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAllTenantRolesResponseBody self = new ListAllTenantRolesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAllTenantRolesResponseBody setData(ListAllTenantRolesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListAllTenantRolesResponseBodyData getData() {
        return this.data;
    }

    public ListAllTenantRolesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAllTenantRolesResponseBodyDataRolesAclFunction extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         */
        @NameInMap("actions")
        @Deprecated
        public java.util.List<String> actions;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("name")
        @Deprecated
        public String name;

        public static ListAllTenantRolesResponseBodyDataRolesAclFunction build(java.util.Map<String, ?> map) throws Exception {
            ListAllTenantRolesResponseBodyDataRolesAclFunction self = new ListAllTenantRolesResponseBodyDataRolesAclFunction();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAclFunction setActions(java.util.List<String> actions) {
            this.actions = actions;
            return this;
        }
        public java.util.List<String> getActions() {
            return this.actions;
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAclFunction setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ListAllTenantRolesResponseBodyDataRolesAclInstance extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         */
        @NameInMap("actions")
        @Deprecated
        public java.util.List<String> actions;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("name")
        @Deprecated
        public String name;

        public static ListAllTenantRolesResponseBodyDataRolesAclInstance build(java.util.Map<String, ?> map) throws Exception {
            ListAllTenantRolesResponseBodyDataRolesAclInstance self = new ListAllTenantRolesResponseBodyDataRolesAclInstance();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAclInstance setActions(java.util.List<String> actions) {
            this.actions = actions;
            return this;
        }
        public java.util.List<String> getActions() {
            return this.actions;
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAclInstance setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ListAllTenantRolesResponseBodyDataRolesAclPackage extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         */
        @NameInMap("actions")
        @Deprecated
        public java.util.List<String> actions;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("name")
        @Deprecated
        public String name;

        public static ListAllTenantRolesResponseBodyDataRolesAclPackage build(java.util.Map<String, ?> map) throws Exception {
            ListAllTenantRolesResponseBodyDataRolesAclPackage self = new ListAllTenantRolesResponseBodyDataRolesAclPackage();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAclPackage setActions(java.util.List<String> actions) {
            this.actions = actions;
            return this;
        }
        public java.util.List<String> getActions() {
            return this.actions;
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAclPackage setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ListAllTenantRolesResponseBodyDataRolesAclProject extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         */
        @NameInMap("actions")
        @Deprecated
        public java.util.List<String> actions;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("name")
        @Deprecated
        public String name;

        public static ListAllTenantRolesResponseBodyDataRolesAclProject build(java.util.Map<String, ?> map) throws Exception {
            ListAllTenantRolesResponseBodyDataRolesAclProject self = new ListAllTenantRolesResponseBodyDataRolesAclProject();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAclProject setActions(java.util.List<String> actions) {
            this.actions = actions;
            return this;
        }
        public java.util.List<String> getActions() {
            return this.actions;
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAclProject setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ListAllTenantRolesResponseBodyDataRolesAclResource extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         */
        @NameInMap("actions")
        @Deprecated
        public java.util.List<String> actions;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("name")
        @Deprecated
        public String name;

        public static ListAllTenantRolesResponseBodyDataRolesAclResource build(java.util.Map<String, ?> map) throws Exception {
            ListAllTenantRolesResponseBodyDataRolesAclResource self = new ListAllTenantRolesResponseBodyDataRolesAclResource();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAclResource setActions(java.util.List<String> actions) {
            this.actions = actions;
            return this;
        }
        public java.util.List<String> getActions() {
            return this.actions;
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAclResource setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ListAllTenantRolesResponseBodyDataRolesAclTable extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         */
        @NameInMap("actions")
        @Deprecated
        public java.util.List<String> actions;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("name")
        @Deprecated
        public String name;

        public static ListAllTenantRolesResponseBodyDataRolesAclTable build(java.util.Map<String, ?> map) throws Exception {
            ListAllTenantRolesResponseBodyDataRolesAclTable self = new ListAllTenantRolesResponseBodyDataRolesAclTable();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAclTable setActions(java.util.List<String> actions) {
            this.actions = actions;
            return this;
        }
        public java.util.List<String> getActions() {
            return this.actions;
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAclTable setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ListAllTenantRolesResponseBodyDataRolesAcl extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         */
        @NameInMap("function")
        @Deprecated
        public java.util.List<ListAllTenantRolesResponseBodyDataRolesAclFunction> function;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         */
        @NameInMap("instance")
        @Deprecated
        public java.util.List<ListAllTenantRolesResponseBodyDataRolesAclInstance> instance;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         */
        @NameInMap("package")
        @Deprecated
        public java.util.List<ListAllTenantRolesResponseBodyDataRolesAclPackage> _package;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         */
        @NameInMap("project")
        @Deprecated
        public java.util.List<ListAllTenantRolesResponseBodyDataRolesAclProject> project;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         */
        @NameInMap("resource")
        @Deprecated
        public java.util.List<ListAllTenantRolesResponseBodyDataRolesAclResource> resource;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         */
        @NameInMap("table")
        @Deprecated
        public java.util.List<ListAllTenantRolesResponseBodyDataRolesAclTable> table;

        public static ListAllTenantRolesResponseBodyDataRolesAcl build(java.util.Map<String, ?> map) throws Exception {
            ListAllTenantRolesResponseBodyDataRolesAcl self = new ListAllTenantRolesResponseBodyDataRolesAcl();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAcl setFunction(java.util.List<ListAllTenantRolesResponseBodyDataRolesAclFunction> function) {
            this.function = function;
            return this;
        }
        public java.util.List<ListAllTenantRolesResponseBodyDataRolesAclFunction> getFunction() {
            return this.function;
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAcl setInstance(java.util.List<ListAllTenantRolesResponseBodyDataRolesAclInstance> instance) {
            this.instance = instance;
            return this;
        }
        public java.util.List<ListAllTenantRolesResponseBodyDataRolesAclInstance> getInstance() {
            return this.instance;
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAcl set_package(java.util.List<ListAllTenantRolesResponseBodyDataRolesAclPackage> _package) {
            this._package = _package;
            return this;
        }
        public java.util.List<ListAllTenantRolesResponseBodyDataRolesAclPackage> get_package() {
            return this._package;
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAcl setProject(java.util.List<ListAllTenantRolesResponseBodyDataRolesAclProject> project) {
            this.project = project;
            return this;
        }
        public java.util.List<ListAllTenantRolesResponseBodyDataRolesAclProject> getProject() {
            return this.project;
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAcl setResource(java.util.List<ListAllTenantRolesResponseBodyDataRolesAclResource> resource) {
            this.resource = resource;
            return this;
        }
        public java.util.List<ListAllTenantRolesResponseBodyDataRolesAclResource> getResource() {
            return this.resource;
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAcl setTable(java.util.List<ListAllTenantRolesResponseBodyDataRolesAclTable> table) {
            this.table = table;
            return this;
        }
        public java.util.List<ListAllTenantRolesResponseBodyDataRolesAclTable> getTable() {
            return this.table;
        }

    }

    public static class ListAllTenantRolesResponseBodyDataRoles extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         */
        @NameInMap("acl")
        @Deprecated
        public ListAllTenantRolesResponseBodyDataRolesAcl acl;

        /**
         * <p>The name of the tenant role. You can query the name by calling ListAllTenantRoles.</p>
         * 
         * <strong>example:</strong>
         * <p>example_reader</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. Query policies by calling GetTenantRolePolicy.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("policy")
        @Deprecated
        public String policy;

        /**
         * <p>The role type. A value of admin indicates an administrator role, and a value of resource indicates a resource role.</p>
         * 
         * <strong>example:</strong>
         * <p>resource</p>
         */
        @NameInMap("type")
        public String type;

        public static ListAllTenantRolesResponseBodyDataRoles build(java.util.Map<String, ?> map) throws Exception {
            ListAllTenantRolesResponseBodyDataRoles self = new ListAllTenantRolesResponseBodyDataRoles();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRoles setAcl(ListAllTenantRolesResponseBodyDataRolesAcl acl) {
            this.acl = acl;
            return this;
        }
        public ListAllTenantRolesResponseBodyDataRolesAcl getAcl() {
            return this.acl;
        }

        public ListAllTenantRolesResponseBodyDataRoles setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        @Deprecated
        public ListAllTenantRolesResponseBodyDataRoles setPolicy(String policy) {
            this.policy = policy;
            return this;
        }
        public String getPolicy() {
            return this.policy;
        }

        public ListAllTenantRolesResponseBodyDataRoles setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListAllTenantRolesResponseBodyData extends TeaModel {
        /**
         * <p>The existing roles in the tenant.</p>
         */
        @NameInMap("roles")
        public java.util.List<ListAllTenantRolesResponseBodyDataRoles> roles;

        public static ListAllTenantRolesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAllTenantRolesResponseBodyData self = new ListAllTenantRolesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAllTenantRolesResponseBodyData setRoles(java.util.List<ListAllTenantRolesResponseBodyDataRoles> roles) {
            this.roles = roles;
            return this;
        }
        public java.util.List<ListAllTenantRolesResponseBodyDataRoles> getRoles() {
            return this.roles;
        }

    }

}
