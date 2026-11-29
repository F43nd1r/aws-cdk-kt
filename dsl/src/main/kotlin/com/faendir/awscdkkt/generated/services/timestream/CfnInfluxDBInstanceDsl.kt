package com.faendir.awscdkkt.generated.services.timestream

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.timestream.CfnInfluxDBInstance
import software.amazon.awscdk.services.timestream.CfnInfluxDBInstanceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnInfluxDBInstance(id: String, initializer: @AwsCdkDsl CfnInfluxDBInstance.() -> Unit = {}): CfnInfluxDBInstance = CfnInfluxDBInstance(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnInfluxDBInstance(
  id: String,
  props: CfnInfluxDBInstanceProps,
  initializer: @AwsCdkDsl CfnInfluxDBInstance.() -> Unit = {},
): CfnInfluxDBInstance = CfnInfluxDBInstance(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnInfluxDBInstance(id: String, initializer: @AwsCdkDsl CfnInfluxDBInstance.Builder.() -> Unit = {}): CfnInfluxDBInstance = CfnInfluxDBInstance.Builder.create(this, id).apply(initializer).build()
