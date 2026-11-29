package com.faendir.awscdkkt.generated.services.codebuild

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.codebuild.Fleet
import software.amazon.awscdk.services.codebuild.FleetProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.fleet(
  id: String,
  props: FleetProps,
  initializer: @AwsCdkDsl Fleet.() -> Unit = {},
): Fleet = Fleet(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildFleet(id: String, initializer: @AwsCdkDsl Fleet.Builder.() -> Unit = {}): Fleet = Fleet.Builder.create(this, id).apply(initializer).build()
