// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class BatchSaveDataPermissionCustomerIdentitiesShrinkRequest extends TeaModel {
    /**
     * <p>The identity mapping list. This parameter is required and must be a JSON array containing 1 to 500 items. Each item includes principal_type, principal_id, and customer_user_id. An empty string for customer_user_id indicates that the binding is cleared.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;EmployeeId&quot;:&quot;084102&quot;,&quot;CustomerUserId&quot;:&quot;emp_001&quot;},{&quot;Email&quot;:&quot;<a href="mailto:lisi@example.com">lisi@example.com</a>&quot;,&quot;CustomerUserId&quot;:&quot;emp_002&quot;}]</p>
     */
    @NameInMap("Bindings")
    public String bindingsShrink;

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

    public static BatchSaveDataPermissionCustomerIdentitiesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchSaveDataPermissionCustomerIdentitiesShrinkRequest self = new BatchSaveDataPermissionCustomerIdentitiesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public BatchSaveDataPermissionCustomerIdentitiesShrinkRequest setBindingsShrink(String bindingsShrink) {
        this.bindingsShrink = bindingsShrink;
        return this;
    }
    public String getBindingsShrink() {
        return this.bindingsShrink;
    }

    public BatchSaveDataPermissionCustomerIdentitiesShrinkRequest setConnectorId(String connectorId) {
        this.connectorId = connectorId;
        return this;
    }
    public String getConnectorId() {
        return this.connectorId;
    }

    public BatchSaveDataPermissionCustomerIdentitiesShrinkRequest setIntegrationId(String integrationId) {
        this.integrationId = integrationId;
        return this;
    }
    public String getIntegrationId() {
        return this.integrationId;
    }

    public BatchSaveDataPermissionCustomerIdentitiesShrinkRequest setUserSourceId(String userSourceId) {
        this.userSourceId = userSourceId;
        return this;
    }
    public String getUserSourceId() {
        return this.userSourceId;
    }

}
