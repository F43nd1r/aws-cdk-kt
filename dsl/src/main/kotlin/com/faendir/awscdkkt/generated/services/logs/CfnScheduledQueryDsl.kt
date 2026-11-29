package com.faendir.awscdkkt.generated.services.logs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.logs.CfnScheduledQuery
import software.amazon.awscdk.services.logs.CfnScheduledQueryProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnScheduledQuery(
  id: String,
  props: CfnScheduledQueryProps,
  initializer: @AwsCdkDsl CfnScheduledQuery.() -> Unit = {},
): CfnScheduledQuery = CfnScheduledQuery(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnScheduledQuery(id: String, initializer: @AwsCdkDsl CfnScheduledQuery.Builder.() -> Unit = {}): CfnScheduledQuery = CfnScheduledQuery.Builder.create(this, id).apply(initializer).build()
