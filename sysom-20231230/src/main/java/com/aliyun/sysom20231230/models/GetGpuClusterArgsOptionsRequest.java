// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class GetGpuClusterArgsOptionsRequest extends TeaModel {
    /**
     * <ol>
     * <li><p>Cluster machine list query scenario:
     * Specify the retrieval type as comm_instance_id_list or instance_id_list.
     * comm_instance_id_list: retrieves only the list of machines in the specified cluster that participate in collective communication.
     * instance_id_list: retrieves the list of all machines in the specified cluster.</p>
     * </li>
     * <li><p>Cluster AI task list query scenario:
     * Specify the retrieval type as comm_task_id_list or task_id_list.
     * comm_task_id_list: retrieves only the list of tasks in the specified cluster that involve collective communication.
     * task_id_list: retrieves the list of all tasks in the specified cluster.</p>
     * </li>
     * <li><p>Cluster AI job pod list query scenario:
     * Specify the retrieval type as comm_pod_list or pod_list.
     * comm_pod_list: retrieves only the list of pods in the specified cluster that participate in collective communication.
     * pod_list: retrieves the list of all pods in the specified cluster.</p>
     * </li>
     * <li><p>Collective communication topology query scenario:
     * communication: retrieves all communication group IDs.
     * channel: retrieves the list of channels under the specified communication group ID.
     * topoType: retrieves the topology types under the specified channel of the specified communication group ID.</p>
     * </li>
     * </ol>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>instance_id_list</p>
     */
    @NameInMap("filterType")
    public String filterType;

    /**
     * <p>The filter conditions in JSON format. The cluster_id field is required. Other supported filter conditions include:</p>
     * <ul>
     * <li>instance_id_list</li>
     * <li>comm_instance_id_list</li>
     * <li>pod_list</li>
     * <li>comm_pod_list</li>
     * <li>communication</li>
     * <li>task_id_list</li>
     * <li>comm_task_id_list</li>
     * <li>channel</li>
     * <li>topoType</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{
     * &quot;cluster_id&quot;: &quot;cluster1&quot;
     * }</p>
     */
    @NameInMap("filterValues")
    public Object filterValues;

    public static GetGpuClusterArgsOptionsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetGpuClusterArgsOptionsRequest self = new GetGpuClusterArgsOptionsRequest();
        return TeaModel.build(map, self);
    }

    public GetGpuClusterArgsOptionsRequest setFilterType(String filterType) {
        this.filterType = filterType;
        return this;
    }
    public String getFilterType() {
        return this.filterType;
    }

    public GetGpuClusterArgsOptionsRequest setFilterValues(Object filterValues) {
        this.filterValues = filterValues;
        return this;
    }
    public Object getFilterValues() {
        return this.filterValues;
    }

}
