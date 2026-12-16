// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class DataResultsValue extends TeaModel {
    /**
     * <p>The route ID corresponding to this result, which is consistent with the key in results.</p>
     * 
     * <strong>example:</strong>
     * <p>hr-cr82undlhtgr01****</p>
     */
    @NameInMap("routeId")
    public String routeId;

    /**
     * <p>The final deletion result of the route. A value of Succeeded indicates that the route is successfully deleted. A value of Failed indicates that the route fails to be deleted.</p>
     * 
     * <strong>example:</strong>
     * <p>Succeeded</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The cause of the deletion failure for the route. This field is returned only when status is Failed.</p>
     * 
     * <strong>example:</strong>
     * <p>ErrorType: Conflict, ErrorCode: DeleteRouteRequireUndeployed, Message: the route orders is in status Deployed, please undeploy it before deleting., Params: [orders Deployed]</p>
     */
    @NameInMap("errorMessage")
    public String errorMessage;

    /**
     * <p>The reason why the route is skipped. This parameter is returned only when status is Skipped.</p>
     * 
     * <strong>example:</strong>
     * <p>route is NotDeployed based on the deploy status read in this batch, no undeploy action is required</p>
     */
    @NameInMap("skipReason")
    public String skipReason;

    public static DataResultsValue build(java.util.Map<String, ?> map) throws Exception {
        DataResultsValue self = new DataResultsValue();
        return TeaModel.build(map, self);
    }

    public DataResultsValue setRouteId(String routeId) {
        this.routeId = routeId;
        return this;
    }
    public String getRouteId() {
        return this.routeId;
    }

    public DataResultsValue setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DataResultsValue setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public DataResultsValue setSkipReason(String skipReason) {
        this.skipReason = skipReason;
        return this;
    }
    public String getSkipReason() {
        return this.skipReason;
    }

}
