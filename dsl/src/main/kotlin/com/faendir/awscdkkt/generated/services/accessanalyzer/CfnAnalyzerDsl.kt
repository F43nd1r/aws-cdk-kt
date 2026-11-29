package com.faendir.awscdkkt.generated.services.accessanalyzer

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.accessanalyzer.CfnAnalyzer
import software.amazon.awscdk.services.accessanalyzer.CfnAnalyzerProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAnalyzer(
  id: String,
  props: CfnAnalyzerProps,
  initializer: @AwsCdkDsl CfnAnalyzer.() -> Unit = {},
): CfnAnalyzer = CfnAnalyzer(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAnalyzer(id: String, initializer: @AwsCdkDsl CfnAnalyzer.Builder.() -> Unit = {}): CfnAnalyzer = CfnAnalyzer.Builder.create(this, id).apply(initializer).build()
