// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class CreateAlertStrategyRequest extends TeaModel {
    /**
     * <p>Specifies whether the alert policy is enabled.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The Kubernetes labels.</p>
     */
    @NameInMap("k8sLabel")
    public Boolean k8sLabel;

    /**
     * <p>The Policy Name of the alerting policy.</p>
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
    public CreateAlertStrategyRequestStrategy strategy;

    public static CreateAlertStrategyRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAlertStrategyRequest self = new CreateAlertStrategyRequest();
        return TeaModel.build(map, self);
    }

    public CreateAlertStrategyRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public CreateAlertStrategyRequest setK8sLabel(Boolean k8sLabel) {
        this.k8sLabel = k8sLabel;
        return this;
    }
    public Boolean getK8sLabel() {
        return this.k8sLabel;
    }

    public CreateAlertStrategyRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateAlertStrategyRequest setStrategy(CreateAlertStrategyRequestStrategy strategy) {
        this.strategy = strategy;
        return this;
    }
    public CreateAlertStrategyRequestStrategy getStrategy() {
        return this.strategy;
    }

    public static class CreateAlertStrategyRequestStrategy extends TeaModel {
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
         * <p>The collection of anomaly metrics that trigger alerts.</p>
         */
        @NameInMap("items")
        public java.util.List<String> items;

        /**
         * <p>The collection of alert levels.</p>
         */
        @NameInMap("levels")
        public java.util.List<String> levels;

        public static CreateAlertStrategyRequestStrategy build(java.util.Map<String, ?> map) throws Exception {
            CreateAlertStrategyRequestStrategy self = new CreateAlertStrategyRequestStrategy();
            return TeaModel.build(map, self);
        }

        public CreateAlertStrategyRequestStrategy setClusters(java.util.List<String> clusters) {
            this.clusters = clusters;
            return this;
        }
        public java.util.List<String> getClusters() {
            return this.clusters;
        }

        public CreateAlertStrategyRequestStrategy setDestinations(java.util.List<Integer> destinations) {
            this.destinations = destinations;
            return this;
        }
        public java.util.List<Integer> getDestinations() {
            return this.destinations;
        }

        public CreateAlertStrategyRequestStrategy setItems(java.util.List<String> items) {
            this.items = items;
            return this;
        }
        public java.util.List<String> getItems() {
            return this.items;
        }

        public CreateAlertStrategyRequestStrategy setLevels(java.util.List<String> levels) {
            this.levels = levels;
            return this;
        }
        public java.util.List<String> getLevels() {
            return this.levels;
        }

    }

}
