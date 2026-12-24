// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_dg20230914.models;

import com.aliyun.tea.*;

public class AddDatabaseListRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request. The client generates the token. The token must be unique across different requests, is case-sensitive, and can be up to 64 ASCII characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>ETnLKlblzczshOTUbOCzxxxx</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The information about the databases to be added.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;host&quot;:&quot;127.0.0.1&quot;,&quot;port&quot;:&quot;3306&quot;,&quot;gatewayId&quot;:&quot;dg-xsdasdasdas****&quot;}]</p>
     */
    @NameInMap("DatabaseString")
    public String databaseString;

    public static AddDatabaseListRequest build(java.util.Map<String, ?> map) throws Exception {
        AddDatabaseListRequest self = new AddDatabaseListRequest();
        return TeaModel.build(map, self);
    }

    public AddDatabaseListRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public AddDatabaseListRequest setDatabaseString(String databaseString) {
        this.databaseString = databaseString;
        return this;
    }
    public String getDatabaseString() {
        return this.databaseString;
    }

}
