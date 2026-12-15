// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class UpdateAlertStrategyRequest extends TeaModel {
    /**
     * <p>Specifies whether the alert policy is enabled.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The ID of the alert policy.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("id")
    public Long id;

    /**
     * <p>The k8s labels.</p>
     */
    @NameInMap("k8sLabel")
    public Boolean k8sLabel;

    /**
     * <p>The alert policy name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>strategy1</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The details of the alert policy.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("strategy")
    public UpdateAlertStrategyRequestStrategy strategy;

    public static UpdateAlertStrategyRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertStrategyRequest self = new UpdateAlertStrategyRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAlertStrategyRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public UpdateAlertStrategyRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public UpdateAlertStrategyRequest setK8sLabel(Boolean k8sLabel) {
        this.k8sLabel = k8sLabel;
        return this;
    }
    public Boolean getK8sLabel() {
        return this.k8sLabel;
    }

    public UpdateAlertStrategyRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateAlertStrategyRequest setStrategy(UpdateAlertStrategyRequestStrategy strategy) {
        this.strategy = strategy;
        return this;
    }
    public UpdateAlertStrategyRequestStrategy getStrategy() {
        return this.strategy;
    }

    public static class UpdateAlertStrategyRequestStrategy extends TeaModel {
        /**
         * <p>The collection of clusters that receive alerts.</p>
         */
        @NameInMap("clusters")
        public java.util.List<String> clusters;

        /**
         * <p>The alert contacts.</p>
         */
        @NameInMap("destinations")
        public java.util.List<Integer> destinations;

        /**
         * <p>The collection of anomaly items that trigger alerts.</p>
         */
        @NameInMap("items")
        public java.util.List<String> items;

        /**
         * <p>The collection of alert levels.</p>
         */
        @NameInMap("levels")
        public java.util.List<String> levels;

        public static UpdateAlertStrategyRequestStrategy build(java.util.Map<String, ?> map) throws Exception {
            UpdateAlertStrategyRequestStrategy self = new UpdateAlertStrategyRequestStrategy();
            return TeaModel.build(map, self);
        }

        public UpdateAlertStrategyRequestStrategy setClusters(java.util.List<String> clusters) {
            this.clusters = clusters;
            return this;
        }
        public java.util.List<String> getClusters() {
            return this.clusters;
        }

        public UpdateAlertStrategyRequestStrategy setDestinations(java.util.List<Integer> destinations) {
            this.destinations = destinations;
            return this;
        }
        public java.util.List<Integer> getDestinations() {
            return this.destinations;
        }

        public UpdateAlertStrategyRequestStrategy setItems(java.util.List<String> items) {
            this.items = items;
            return this;
        }
        public java.util.List<String> getItems() {
            return this.items;
        }

        public UpdateAlertStrategyRequestStrategy setLevels(java.util.List<String> levels) {
            this.levels = levels;
            return this;
        }
        public java.util.List<String> getLevels() {
            return this.levels;
        }

    }

}
