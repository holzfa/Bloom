package entityTree

abstract class SequentialIdGenerator {
    protected var currentId: Int = 0

    protected fun newId(): Int = currentId++
}