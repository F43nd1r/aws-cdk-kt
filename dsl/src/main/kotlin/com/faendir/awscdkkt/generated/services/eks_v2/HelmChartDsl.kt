package com.faendir.awscdkkt.generated.services.eks_v2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eks_v2.HelmChart
import software.amazon.awscdk.services.eks_v2.HelmChartProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.helmChart(
  id: String,
  props: HelmChartProps,
  initializer: @AwsCdkDsl HelmChart.() -> Unit = {},
): HelmChart = HelmChart(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildHelmChart(id: String, initializer: @AwsCdkDsl HelmChart.Builder.() -> Unit = {}): HelmChart = HelmChart.Builder.create(this, id).apply(initializer).build()
