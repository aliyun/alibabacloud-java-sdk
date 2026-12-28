// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class BatchSaveDataPermissionCustomerIdentitiesRequest extends TeaModel {
    /**
     * <p>The identity mapping list. This parameter is required and must be a JSON array containing 1 to 500 items. Each item includes principal_type, principal_id, and customer_user_id. An empty string for customer_user_id indicates that the binding is cleared.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;EmployeeId&quot;:&quot;084102&quot;,&quot;CustomerUserId&quot;:&quot;emp_001&quot;},{&quot;Email&quot;:&quot;<a href="mailto:lisi@example.com">lisi@example.com</a>&quot;,&quot;CustomerUserId&quot;:&quot;emp_002&quot;}]</p>
     */
    @NameInMap("Bindings")
    public java.util.List<BatchSaveDataPermissionCustomerIdentitiesRequestBindings> bindings;

    /**
     * <p>The connector ID. Specify either this parameter or IntegrationId.</p>
     * 
     * <strong>example:</strong>
     * <p>conn_01j8example001</p>
     */
    @NameInMap("ConnectorId")
    public String connectorId;

    /**
     * <p>The permission integration ID. Specify either this parameter or ConnectorId.</p>
     * 
     * <strong>example:</strong>
     * <p>dpint_01j8example001</p>
     */
    @NameInMap("IntegrationId")
    public String integrationId;

    /**
     * <p>The business identity system ID. This parameter is optional. If omitted, the default business identity system of the current database is used.</p>
     * 
     * <strong>example:</strong>
     * <p>dpus_01j8example001</p>
     */
    @NameInMap("UserSourceId")
    public String userSourceId;

    public static BatchSaveDataPermissionCustomerIdentitiesRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchSaveDataPermissionCustomerIdentitiesRequest self = new BatchSaveDataPermissionCustomerIdentitiesRequest();
        return TeaModel.build(map, self);
    }

    public BatchSaveDataPermissionCustomerIdentitiesRequest setBindings(java.util.List<BatchSaveDataPermissionCustomerIdentitiesRequestBindings> bindings) {
        this.bindings = bindings;
        return this;
    }
    public java.util.List<BatchSaveDataPermissionCustomerIdentitiesRequestBindings> getBindings() {
        return this.bindings;
    }

    public BatchSaveDataPermissionCustomerIdentitiesRequest setConnectorId(String connectorId) {
        this.connectorId = connectorId;
        return this;
    }
    public String getConnectorId() {
        return this.connectorId;
    }

    public BatchSaveDataPermissionCustomerIdentitiesRequest setIntegrationId(String integrationId) {
        this.integrationId = integrationId;
        return this;
    }
    public String getIntegrationId() {
        return this.integrationId;
    }

    public BatchSaveDataPermissionCustomerIdentitiesRequest setUserSourceId(String userSourceId) {
        this.userSourceId = userSourceId;
        return this;
    }
    public String getUserSourceId() {
        return this.userSourceId;
    }

    public static class BatchSaveDataPermissionCustomerIdentitiesRequestBindings extends TeaModel {
        /**
         * <p>The business system user ID. The user ID in the target business system. In MaxCompute or DLF scenarios, you can pass the execution RAM role name or ARN. If this parameter is omitted or an empty string is passed, the binding is cleared.</p>
         * 
         * <strong>example:</strong>
         * <p>emp_001</p>
         */
        @NameInMap("CustomerUserId")
        public String customerUserId;

        /**
         * <p>The enterprise email address. Specify exactly one of this parameter, EmployeeId, or PrincipalId. Identifies the member by the unique enterprise email address associated within the tenant.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:zhangsan@example.com">zhangsan@example.com</a></p>
         */
        @NameInMap("Email")
        public String email;

        /**
         * <p>The enterprise employee ID. Specify exactly one of this parameter, Email, or PrincipalId. Identifies the member by the unique enterprise employee ID associated within the tenant.</p>
         * 
         * <strong>example:</strong>
         * <p>084102</p>
         */
        @NameInMap("EmployeeId")
        public String employeeId;

        /**
         * <p>The principal ID. Specify exactly one of this parameter, EmployeeId, or Email. This parameter serves as the ultimate fallback identifier. It represents the stable principal_id of the member in ADA or the Alibaba Cloud RAM principal ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ada-1000000000000001</p>
         */
        @NameInMap("PrincipalId")
        public String principalId;

        /**
         * <p>The principal type. This parameter is optional. Default value: User. Valid values: User and RamRole. RamRole can only be used with PrincipalId.</p>
         * 
         * <strong>example:</strong>
         * <p>User</p>
         */
        @NameInMap("PrincipalType")
        public String principalType;

        public static BatchSaveDataPermissionCustomerIdentitiesRequestBindings build(java.util.Map<String, ?> map) throws Exception {
            BatchSaveDataPermissionCustomerIdentitiesRequestBindings self = new BatchSaveDataPermissionCustomerIdentitiesRequestBindings();
            return TeaModel.build(map, self);
        }

        public BatchSaveDataPermissionCustomerIdentitiesRequestBindings setCustomerUserId(String customerUserId) {
            this.customerUserId = customerUserId;
            return this;
        }
        public String getCustomerUserId() {
            return this.customerUserId;
        }

        public BatchSaveDataPermissionCustomerIdentitiesRequestBindings setEmail(String email) {
            this.email = email;
            return this;
        }
        public String getEmail() {
            return this.email;
        }

        public BatchSaveDataPermissionCustomerIdentitiesRequestBindings setEmployeeId(String employeeId) {
            this.employeeId = employeeId;
            return this;
        }
        public String getEmployeeId() {
            return this.employeeId;
        }

        public BatchSaveDataPermissionCustomerIdentitiesRequestBindings setPrincipalId(String principalId) {
            this.principalId = principalId;
            return this;
        }
        public String getPrincipalId() {
            return this.principalId;
        }

        public BatchSaveDataPermissionCustomerIdentitiesRequestBindings setPrincipalType(String principalType) {
            this.principalType = principalType;
            return this;
        }
        public String getPrincipalType() {
            return this.principalType;
        }

    }

}
