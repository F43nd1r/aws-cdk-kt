package com.faendir.awscdkkt.generated.services.events

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.events.Connection
import software.amazon.awscdk.services.events.ConnectionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.connection(
  id: String,
  props: ConnectionProps,
  initializer: @AwsCdkDsl Connection.() -> Unit = {},
): Connection = Connection(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildConnection(id: String, initializer: @AwsCdkDsl Connection.Builder.() -> Unit = {}): Connection = Connection.Builder.create(this, id).apply(initializer).build()
